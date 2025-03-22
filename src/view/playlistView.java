package view;

import model.song;
import model.playlist;
import java.util.Scanner;

@SuppressWarnings("unused")
public class playlistView {
    private Scanner scanner;

    public playlistView() {
        scanner = new Scanner(System.in);
    }

    public int showMenu() {
        System.out.println("\n=== Playlist Menu ===");
        System.out.println("1. Create Playlist");
        System.out.println("2. Add Song");
        System.out.println("3. Show Playlist");
        System.out.println("4. Remove Song");
        System.out.println("5. Delete Playlist");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
        return scanner.nextInt();
    }

    public String getInput(String message) {
        System.out.print(message);
        scanner.nextLine(); // Clear buffer
        return scanner.nextLine();
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
