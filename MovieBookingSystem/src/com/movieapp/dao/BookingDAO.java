package com.movieapp.dao;

import com.movieapp.model.Booking;
import com.movieapp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // Books the given show_seat ids for a user. Re-checks seat availability inside a transaction
    // to prevent double booking. Returns the new booking id, or -1 on failure.
    public int createBooking(int userId, int showId, List<Integer> showSeatIds, double totalAmount) {
        String checkSql = "SELECT status FROM show_seats WHERE id = ? FOR UPDATE";
        String lockSql = "UPDATE show_seats SET status = 'BOOKED' WHERE id = ? AND status = 'AVAILABLE'";
        String insertBooking = "INSERT INTO bookings (user_id, show_id, total_amount, status) VALUES (?, ?, ?, 'CONFIRMED')";
        String insertBookingSeat = "INSERT INTO booking_seats (booking_id, show_seat_id) VALUES (?, ?)";

        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Lock and verify every requested seat is still available
            for (Integer showSeatId : showSeatIds) {
                try (PreparedStatement ps = con.prepareStatement(lockSql)) {
                    ps.setInt(1, showSeatId);
                    int updated = ps.executeUpdate();
                    if (updated == 0) {
                        // Seat already booked by someone else - abort
                        con.rollback();
                        return -1;
                    }
                }
            }

            int bookingId;
            try (PreparedStatement ps = con.prepareStatement(insertBooking, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, userId);
                ps.setInt(2, showId);
                ps.setDouble(3, totalAmount);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    bookingId = keys.getInt(1);
                }
            }

            try (PreparedStatement ps = con.prepareStatement(insertBookingSeat)) {
                for (Integer showSeatId : showSeatIds) {
                    ps.setInt(1, bookingId);
                    ps.setInt(2, showSeatId);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            con.commit();
            return bookingId;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (con != null) con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return -1;
        } finally {
            try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.*, m.title AS movie_title, t.name AS theatre_name, s.show_date, s.show_time, " +
                     "GROUP_CONCAT(se.seat_number ORDER BY se.seat_number SEPARATOR ', ') AS seat_numbers " +
                     "FROM bookings b " +
                     "JOIN shows s ON b.show_id = s.id " +
                     "JOIN movies m ON s.movie_id = m.id " +
                     "JOIN screens sc ON s.screen_id = sc.id " +
                     "JOIN theatres t ON sc.theatre_id = t.id " +
                     "JOIN booking_seats bs ON bs.booking_id = b.id " +
                     "JOIN show_seats ss ON bs.show_seat_id = ss.id " +
                     "JOIN seats se ON ss.seat_id = se.id " +
                     "WHERE b.user_id = ? " +
                     "GROUP BY b.id " +
                     "ORDER BY b.booking_time DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Booking getBookingById(int id) {
        String sql = "SELECT b.*, m.title AS movie_title, t.name AS theatre_name, s.show_date, s.show_time, " +
                     "GROUP_CONCAT(se.seat_number ORDER BY se.seat_number SEPARATOR ', ') AS seat_numbers " +
                     "FROM bookings b " +
                     "JOIN shows s ON b.show_id = s.id " +
                     "JOIN movies m ON s.movie_id = m.id " +
                     "JOIN screens sc ON s.screen_id = sc.id " +
                     "JOIN theatres t ON sc.theatre_id = t.id " +
                     "JOIN booking_seats bs ON bs.booking_id = b.id " +
                     "JOIN show_seats ss ON bs.show_seat_id = ss.id " +
                     "JOIN seats se ON ss.seat_id = se.id " +
                     "WHERE b.id = ? " +
                     "GROUP BY b.id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Cancels a booking and releases its seats back to AVAILABLE
    public boolean cancelBooking(int bookingId, int userId) {
        String selectSeats = "SELECT show_seat_id FROM booking_seats WHERE booking_id = ?";
        String releaseSeat = "UPDATE show_seats SET status = 'AVAILABLE' WHERE id = ?";
        String updateBooking = "UPDATE bookings SET status = 'CANCELLED' WHERE id = ? AND user_id = ?";
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            List<Integer> seatIds = new ArrayList<>();
            try (PreparedStatement ps = con.prepareStatement(selectSeats)) {
                ps.setInt(1, bookingId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) seatIds.add(rs.getInt(1));
                }
            }

            try (PreparedStatement ps = con.prepareStatement(releaseSeat)) {
                for (Integer seatId : seatIds) {
                    ps.setInt(1, seatId);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            int updated;
            try (PreparedStatement ps = con.prepareStatement(updateBooking)) {
                ps.setInt(1, bookingId);
                ps.setInt(2, userId);
                updated = ps.executeUpdate();
            }

            con.commit();
            return updated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            try { if (con != null) con.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            return false;
        } finally {
            try { if (con != null) { con.setAutoCommit(true); con.close(); } } catch (SQLException e) { e.printStackTrace(); }
        }
    }

    public int countBookings() {
        String sql = "SELECT COUNT(*) FROM bookings WHERE status = 'CONFIRMED'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double totalRevenue() {
        String sql = "SELECT COALESCE(SUM(total_amount),0) FROM bookings WHERE status = 'CONFIRMED'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Booking b = new Booking();
        b.setId(rs.getInt("id"));
        b.setUserId(rs.getInt("user_id"));
        b.setShowId(rs.getInt("show_id"));
        b.setTotalAmount(rs.getDouble("total_amount"));
        Timestamp ts = rs.getTimestamp("booking_time");
        b.setBookingTime(ts != null ? ts.toString() : "");
        b.setStatus(rs.getString("status"));
        b.setMovieTitle(rs.getString("movie_title"));
        b.setTheatreName(rs.getString("theatre_name"));
        Date d = rs.getDate("show_date");
        b.setShowDate(d != null ? d.toString() : "");
        b.setShowTime(rs.getString("show_time"));
        b.setSeatNumbers(rs.getString("seat_numbers"));
        return b;
    }
}
