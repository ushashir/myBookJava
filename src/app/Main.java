// File: src/app/Main.java
package app;


import app.models.Book;
import app.services.BookManager;
import app.exceptions.BookNotFoundException;
import app.exceptions.DuplicateBookException;
import app.exceptions.InvalidBookDataException;


import java.util.List;
import java.util.Scanner;


public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BookManager manager = new BookManager();


    public static void main(String[] args) {
        seedSampleData();
        printWelcome();
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose option: ");
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1" -> handleAddBook();
                case "2" -> handleRemoveBook();
                case "3" -> handleFindById();
                case "4" -> handleSearchByTitle();
                case "5" -> handleListAll();
                case "6" -> handleUpdateBook();
                case "0" -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Unknown option. Try again.");
            }
            System.out.println();
        }
    }


    private static void seedSampleData() {
        try {
            manager.addBook(new Book(1, "Clean Code", "Robert C. Martin", 2008));
            manager.addBook(new Book(2, "Effective Java", "Joshua Bloch", 2018));
            manager.addBook(new Book(3, "Java: The Complete Reference", "Herbert Schildt", 2019));
        } catch (Exception ignored) {}
    }


    private static void printWelcome() {
        System.out.println("=== Book Manager CLI ===");