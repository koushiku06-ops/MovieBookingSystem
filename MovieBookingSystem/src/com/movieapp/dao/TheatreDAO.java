package com.movieapp.dao;

import com.movieapp.model.Theatre;
import com.movieapp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TheatreDAO {

    public List<Theatre> getAllTheatres() {
        List<Theatre> list = new ArrayList<>();
        String sql = "SELECT * FROM theatres ORDER BY id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Theatres that currently have at least one show for the given movie
    public List<Theatre> getTheatresForMovie(int movieId) {
        List<Theatre> list = new ArrayList<>();
        String sql = "SELECT DISTINCT t.* FROM theatres t " +
                     "JOIN screens sc ON sc.theatre_id = t.id " +
                     "JOIN shows s ON s.screen_id = sc.id " +
                     "WHERE s.movie_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Theatre getTheatreById(int id) {
        String sql = "SELECT * FROM theatres WHERE id = ?";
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

    public boolean addTheatre(Theatre t) {
        String sql = "INSERT INTO theatres (name, location, city) VALUES (?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getName());
            ps.setString(2, t.getLocation());
            ps.setString(3, t.getCity());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateTheatre(Theatre t) {
        String sql = "UPDATE theatres SET name=?, location=?, city=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, t.getName());
            ps.setString(2, t.getLocation());
            ps.setString(3, t.getCity());
            ps.setInt(4, t.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteTheatre(int id) {
        String sql = "DELETE FROM theatres WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Theatre mapRow(ResultSet rs) throws SQLException {
        Theatre t = new Theatre();
        t.setId(rs.getInt("id"));
        t.setName(rs.getString("name"));
        t.setLocation(rs.getString("location"));
        t.setCity(rs.getString("city"));
        return t;
    }
}
