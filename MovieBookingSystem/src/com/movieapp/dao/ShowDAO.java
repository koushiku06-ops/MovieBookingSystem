package com.movieapp.dao;

import com.movieapp.model.Show;
import com.movieapp.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShowDAO {

    public List<Show> getAllShows() {
        List<Show> list = new ArrayList<>();
        String sql = "SELECT s.*, m.title AS movie_title, t.name AS theatre_name, sc.name AS screen_name " +
                     "FROM shows s " +
                     "JOIN movies m ON s.movie_id = m.id " +
                     "JOIN screens sc ON s.screen_id = sc.id " +
                     "JOIN theatres t ON sc.theatre_id = t.id " +
                     "ORDER BY s.show_date, s.show_time";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Shows for a movie at a specific theatre
    public List<Show> getShowsForMovieAndTheatre(int movieId, int theatreId) {
        List<Show> list = new ArrayList<>();
        String sql = "SELECT s.*, m.title AS movie_title, t.name AS theatre_name, sc.name AS screen_name " +
                     "FROM shows s " +
                     "JOIN movies m ON s.movie_id = m.id " +
                     "JOIN screens sc ON s.screen_id = sc.id " +
                     "JOIN theatres t ON sc.theatre_id = t.id " +
                     "WHERE s.movie_id = ? AND t.id = ? " +
                     "ORDER BY s.show_date, s.show_time";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, movieId);
            ps.setInt(2, theatreId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Show getShowById(int id) {
        String sql = "SELECT s.*, m.title AS movie_title, t.name AS theatre_name, sc.name AS screen_name " +
                     "FROM shows s " +
                     "JOIN movies m ON s.movie_id = m.id " +
                     "JOIN screens sc ON s.screen_id = sc.id " +
                     "JOIN theatres t ON sc.theatre_id = t.id " +
                     "WHERE s.id = ?";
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

    // Creates a show AND copies the screen's seats into show_seats (all AVAILABLE)
    public boolean addShowWithSeats(Show show) {
        String insertShow = "INSERT INTO shows (movie_id, screen_id, show_date, show_time, price) VALUES (?,?,?,?,?)";
        String copySeats = "INSERT INTO show_seats (show_id, seat_id, status) SELECT ?, id, 'AVAILABLE' FROM seats WHERE screen_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            int showId;
            try (PreparedStatement ps = con.prepareStatement(insertShow, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, show.getMovieId());
                ps.setInt(2, show.getScreenId());
                ps.setString(3, show.getShowDate());
                ps.setString(4, show.getShowTime());
                ps.setDouble(5, show.getPrice());
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    keys.next();
                    showId = keys.getInt(1);
                }
            }
            try (PreparedStatement ps = con.prepareStatement(copySeats)) {
                ps.setInt(1, showId);
                ps.setInt(2, show.getScreenId());
                ps.executeUpdate();
            }
            con.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteShow(int id) {
        String sql = "DELETE FROM shows WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int countShows() {
        String sql = "SELECT COUNT(*) FROM shows";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Show mapRow(ResultSet rs) throws SQLException {
        Show s = new Show();
        s.setId(rs.getInt("id"));
        s.setMovieId(rs.getInt("movie_id"));
        s.setScreenId(rs.getInt("screen_id"));
        Date d = rs.getDate("show_date");
        s.setShowDate(d != null ? d.toString() : "");
        s.setShowTime(rs.getString("show_time"));
        s.setPrice(rs.getDouble("price"));
        s.setMovieTitle(rs.getString("movie_title"));
        s.setTheatreName(rs.getString("theatre_name"));
        s.setScreenName(rs.getString("screen_name"));
        return s;
    }
}
