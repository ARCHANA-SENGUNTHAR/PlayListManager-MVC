package view;

import java.util.Scanner;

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

        int choice = scanner.nextInt();
        scanner.nextLine(); // FIX: Consume leftover newline
        return choice;
    }

    public String getInput(String message) {
        System.out.print(message);
        return scanner.nextLine().trim(); // Do NOT clear buffer here
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}