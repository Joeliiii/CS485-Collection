package com.example.collection.dao;

import com.example.collection.db.DBConnection;
import com.example.collection.model.modelledGenre;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GenreDAO {

    private static final String INSERT =
            "INSERT INTO Genre (Name, Description) VALUES (?, ?)";

    private static final String SELECT_ID =
            "SELECT Genre_ID, Name, Description FROM Genre WHERE Genre_ID=?";

    private static final String SELECT_ALL =
            "SELECT Genre_ID, Name, Description FROM Genre ORDER BY Genre_ID";

    private static final String UPDATE =
            "UPDATE Genre SET Name=?, Description=? WHERE Genre_ID=?";

    private static final String DELETE =
            "DELETE FROM Genre WHERE Genre_ID=?";

    private static final String DELETE_ALL =
            "DELETE FROM Genre";


    public modelledGenre create(modelledGenre g) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, g.getName());
            ps.setString(2, g.getDescription());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) g.setGenreId(rs.getInt(1));

            return g;
        }
    }

    public Optional<modelledGenre> findById(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ID)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(new modelledGenre(
                        rs.getInt("Genre_ID"),
                        rs.getString("Name"),
                        rs.getString("Description")
                ));
            }
        }
        return Optional.empty();
    }

    public List<modelledGenre> findAll() throws SQLException {
        List<modelledGenre> result = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.add(new modelledGenre(
                        rs.getInt("Genre_ID"),
                        rs.getString("Name"),
                        rs.getString("Description")
                ));
            }
        }

        return result;
    }

    public boolean update(modelledGenre g) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE)) {

            ps.setString(1, g.getName());
            ps.setString(2, g.getDescription());
            ps.setInt(3, g.getGenreId());

            return ps.executeUpdate() == 1;
        }
    }

    public boolean delete(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        }
    }

    // test helper
    public int deleteAll() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_ALL)) {
            return ps.executeUpdate();
        }
    }
}
