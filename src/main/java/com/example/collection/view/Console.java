package com.example.collection.view;

import java.util.Scanner;

public class Console {

    private final Scanner scanner = new Scanner(System.in);

    public int menu() {
        System.out.println("\n=== Genre CRUD ===");
        System.out.println("1) Create");
        System.out.println("2) List All");
        System.out.println("3) Find By ID");
        System.out.println("4) Update");
        System.out.println("5) Delete");
        System.out.println("0) Quit");
        return readInt("Choose: ");
    }

    public void println(String s) { System.out.println(s); }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
            }
        }
    }
}
