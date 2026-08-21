package com.movieapp.dao;

import com.movieapp.model.Screen;
import com.movieapp.model.Seat;
import com.movieapp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScreenDAO {

    public List<Screen> getAllScreens() {
        List<Screen> list = new ArrayList<>();
        String sql = "SELECT sc.*, t.name AS theatre_name FROM screens sc JOIN theatres t ON sc.theatre_id = t.id ORDER BY sc.id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Screen> getScreensByTheatre(int theatreId) {
        List<Screen> list = new ArrayList<>();
        String sql = "SELECT sc.*, t.name AS theatre_name FROM screens sc JOIN theatres t ON sc.theatre_id = t.id WHERE sc.theatre_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, theatreId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Screen getScreenById(int id) {
        String sql = "SELECT sc.*, t.name AS theatre_name FROM screens sc JOIN theatres t ON sc.theatre_id = t.id WHERE sc.id = ?";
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

    // Adds a screen AND auto-generates its physical seats (60% Regular, 25% Premium, 15% VIP), 10 seats per row.
    public boolean addScreenWithSeats(Screen screen) {
        String insertScreen = "INSERT INTO screens (theatre_id, name, total_seats) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            int screenId;
            try (PreparedStatement ps = con.prepareStatement(insertScreen, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, screen.getTheatreId());
                ps.setString(2, screen.getName());
                ps.setInt(3, screen.getTotalSeats());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    screenId = keys.getInt(1);
                }
            }

            int total = screen.getTotalSeats();
            int regularCount = (int) Math.round(total * 0.6);
            int premiumCount = (int) Math.round(total * 0.25);
            int vipCount = total - regularCount - premiumCount;

            String insertSeat = "INSERT INTO seats (screen_id, seat_number, seat_type) VALUES (?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(insertSeat)) {
                int seatCounter = 0;
                seatCounter = insertSeatBatch(ps, screenId, "REGULAR", regularCount, seatCounter);
                seatCounter = insertSeatBatch(ps, screenId, "PREMIUM", premiumCount, seatCounter);
                insertSeatBatch(ps, screenId, "VIP", vipCount, seatCounter);
            }

            con.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private int insertSeatBatch(PreparedStatement ps, int screenId, String type, int count, int seatCounter) throws SQLException {
        for (int i = 0; i < count; i++) {
            seatCounter++;
            char row = (char) ('A' + (seatCounter - 1) / 10);
            int col = ((seatCounter - 1) % 10) + 1;
            String seatNumber = row + "" + col;
            ps.setInt(1, screenId);
            ps.setString(2, seatNumber);
            ps.setString(3, type);
            ps.addBatch();
        }
        ps.executeBatch();
        return seatCounter;
    }

    public boolean deleteScreen(int id) {
        String sql = "DELETE FROM screens WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Seat> getSeatsByScreen(int screenId) {
        List<Seat> list = new ArrayList<>();
        String sql = "SELECT * FROM seats WHERE screen_id = ? ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, screenId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Seat s = new Seat();
                    s.setId(rs.getInt("id"));
                    s.setScreenId(rs.getInt("screen_id"));
                    s.setSeatNumber(rs.getString("seat_number"));
                    s.setSeatType(rs.getString("seat_type"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Screen mapRow(ResultSet rs) throws SQLException {
        Screen sc = new Screen();
        sc.setId(rs.getInt("id"));
        sc.setTheatreId(rs.getInt("theatre_id"));
        sc.setName(rs.getString("name"));
        sc.setTotalSeats(rs.getInt("total_seats"));
        sc.setTheatreName(rs.getString("theatre_name"));
        return sc;
    }
}
