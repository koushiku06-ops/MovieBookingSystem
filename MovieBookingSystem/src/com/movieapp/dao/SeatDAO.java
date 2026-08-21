package com.movieapp.dao;

import com.movieapp.model.ShowSeat;
import com.movieapp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SeatDAO {

    public List<ShowSeat> getShowSeats(int showId) {
        List<ShowSeat> list = new ArrayList<>();
        String sql = "SELECT ss.*, se.seat_number, se.seat_type FROM show_seats ss " +
                     "JOIN seats se ON ss.seat_id = se.id " +
                     "WHERE ss.show_id = ? ORDER BY se.id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, showId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ShowSeat ss = new ShowSeat();
                    ss.setId(rs.getInt("id"));
                    ss.setShowId(rs.getInt("show_id"));
                    ss.setSeatId(rs.getInt("seat_id"));
                    ss.setStatus(rs.getString("status"));
                    ss.setSeatNumber(rs.getString("seat_number"));
                    ss.setSeatType(rs.getString("seat_type"));
                    list.add(ss);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Returns the price multiplier for a seat type
    public static double priceMultiplier(String seatType) {
        if ("PREMIUM".equalsIgnoreCase(seatType)) return 1.5;
        if ("VIP".equalsIgnoreCase(seatType)) return 2.0;
        return 1.0; // REGULAR
    }
}
