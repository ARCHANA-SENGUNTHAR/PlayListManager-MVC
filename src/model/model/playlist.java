package model;

import java.util.*;

public class playlist {
    private int id;
    private String name;
    private List<song> songs;

    public playlist(int id, String name, List<song> songs) {
        this.id = id;
        this.name = name;
        this.songs = songs;
    }

    public playlist(String name) {
        this(0, name, null);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<song> getSongs() {
        return songs;
    }
}
