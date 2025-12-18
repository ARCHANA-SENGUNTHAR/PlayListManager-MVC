package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.playlist;

public class playlistdao {
    public void createPlaylist(String name) {
        String sql = "INSERT INTO playlists (name) VALUES (?)";
        try (Connection conn = dbConnect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<playlist> getAllPlaylists() {
        List<playlist> playlists = new ArrayList<>();
        String sql = "SELECT * FROM playlists";
        try (Connection conn = dbConnect.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                playlists.add(new playlist(rs.getInt("id"), rs.getString("name"), null));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return playlists;
    }

    public void deletePlaylist(int playlistId) {
        String sql = "DELETE FROM playlists WHERE id = ?";
        try (Connection conn = dbConnect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, playlistId);
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Playlist deleted successfully.");
            } else {
                System.out.println("Playlist not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
