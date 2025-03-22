package controller;

import java.util.List;

import dao.playlistdao;
import dao.songdao;
import model.song;
import view.playlistView;

public class playlistController {
    private playlistdao playlistDAO = new playlistdao();
    private songdao songDAO = new songdao();
    private playlistView view;

    public playlistController(playlistView view) {
        this.view = view;
    }

    @SuppressWarnings("static-access")
    public void start() {
        boolean running = true;
        while (running) {
            int choice = view.showMenu();
            switch (choice) {
                case 1:
                    String name = view.getInput("Enter Playlist Name: ");
                    playlistDAO.createPlaylist(name);
                    view.displayMessage("Playlist created!");
                    break;
                case 2:
                    int playlistId = Integer.parseInt(view.getInput("Enter Playlist ID: "));
                    String title = view.getInput("Enter Song Title: ");
                    String artist = view.getInput("Enter Artist: ");
                    int duration = Integer.parseInt(view.getInput("Enter Duration (sec): "));
                    songDAO.addSong(new song(title, artist, duration, playlistId));
                    view.displayMessage("Song added!");
                    break;
                case 3:
                    playlistId = Integer.parseInt(view.getInput("Enter Playlist ID to View: "));
                    List<song> songs = songDAO.getSongsByPlaylist(playlistId);
                    if (songs.isEmpty()) {
                        view.displayMessage("This playlist has no songs.");
                    } else {
                        for (song Song : songs) {
                            view.displayMessage(Song.toString());
                        }
                    }
                    break;
                case 4:
                    // Remove song logic
                    playlistId = Integer.parseInt(view.getInput("Enter Playlist ID: "));
                    String songTitleToRemove = view.getInput("Enter Song Title to Remove: ");
                    List<song> playlistSongs = songDAO.getSongsByPlaylist(playlistId);
                    song songToRemove = null;

                    // Find the song to remove
                    for (song Song : playlistSongs) {
                        if (Song.getTitle().equalsIgnoreCase(songTitleToRemove)) {
                            songToRemove = Song;
                            break;
                        }
                    }
                    // Remove the song if found
                    if (songToRemove != null) {
                        songDAO.removeSong(songToRemove);
                        view.displayMessage("Song removed successfully.");
                    } else {
                        view.displayMessage("Song not found in the playlist.");
                    }
                    break;
                case 5:
                    // Remove playlist logic
                    playlistId = Integer.parseInt(view.getInput("Enter Playlist ID to Delete: "));
                    playlistDAO.deletePlaylist(playlistId);
                    break;
                case 6:
                    view.displayMessage("Exiting...");
                    running = false;
                    break;
                default:
                    view.displayMessage("Invalid choice.");
            }
        }
    }
}
