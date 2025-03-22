package main;

import controller.playlistController;
import view.playlistView;

public class Main {
    public static void main(String[] args) {
        playlistView view = new playlistView();
        playlistController controller = new playlistController(view);
        controller.start();
    }
}
