package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.song;

public class songdao {
    public void addSong(song Song) {
        String sql = "INSERT INTO songs (title, artist, duration, playlist_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbConnect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, Song.getTitle());
            stmt.setString(2, Song.getArtist());
            stmt.setInt(3, Song.getDuration());
            stmt.setInt(4, Song.getPlaylistId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<song> getSongsByPlaylist(int playlistId) {
        List<song> songs = new ArrayList<>();
        String sql = "SELECT * FROM songs WHERE playlist_id = ?";
        try (Connection conn = dbConnect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, playlistId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                songs.add(new song(rs.getInt("id"), rs.getString("title"), rs.getString("artist"),
                        rs.getInt("duration"), playlistId));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return songs;
    }

    public void removeSong(song Song) {
        String sql = "DELETE FROM songs WHERE id = ?";
        try (Connection conn = dbConnect.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, Song.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
