package model;

public class song {
    private int id;
    private String title;
    private String artist;
    private int duration;
    private int playlistId;

    public song(int id, String title, String artist, int duration, int playlistId) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.playlistId = playlistId;
    }

    public song(String title, String artist, int duration, int playlistId) {
        this(0, title, artist, duration, playlistId);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDuration() {
        return duration;
    }

    public int getPlaylistId() {
        return playlistId;
    }

    @Override
    public String toString() {
        return title + " - " + artist + " (" + duration + " sec)";
    }
}
