package com.demo.test;
import java.util.HashMap;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class BookStore {
    public static void main(String[] args) {
        HashMap<Integer, String> books = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        System.out.println("Enter 7 unique book names:");

        while (count < 7) {
            System.out.print("Book " + (count + 1) + ": ");
            String bookName = scanner.nextLine();

            if (books.containsValue(bookName)) {
                System.out.println("Duplicate entry! Please enter a different book name.");
            } else {
                books.put(count + 1, bookName);
                count++;
            }
        }

        // Write to file.txt
        try {
            FileWriter writer = new FileWriter("file.txt");
            for (int key : books.keySet()) {
                writer.write("Book " + key + ": " + books.get(key) + "\n");
            }
            writer.close();
            System.out.println("\nBook list saved to file.txt successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }

        scanner.close();
    }
}
