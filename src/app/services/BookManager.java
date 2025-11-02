// File: src/app/services/BookManager.java
package app.services;


import app.models.Book;
import app.exceptions.BookNotFoundException;
import app.exceptions.DuplicateBookException;
import app.exceptions.InvalidBookDataException;


import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;


public class BookManager {
    // Use a HashMap for fast lookup by id
    private final Map<Integer, Book> books = new HashMap<>();


    public void addBook(Book book) throws DuplicateBookException, InvalidBookDataException {
        validateBook(book);
        if (books.containsKey(book.getId())) {
            throw new DuplicateBookException("A book with id " + book.getId() + " already exists.");
        }
        books.put(book.getId(), book);
    }


    public void removeBook(int id) throws BookNotFoundException {
        if (!books.containsKey(id)) {
            throw new BookNotFoundException("Book with id " + id + " not found.");
        }
        books.remove(id);
    }


    public Book findById(int id) throws BookNotFoundException {
        Book b = books.get(id);
        if (b == null) throw new BookNotFoundException("Book with id " + id + " not found.");
        return b;
    }


    public List<Book> searchByTitle(String query) {
        String q = query.toLowerCase(Locale.ROOT).trim();
        return books.values().stream()
                .filter(b -> b.getTitle().toLowerCase(Locale.ROOT).contains(q))
                .collect(Collectors.toList());
    }


    public List<Book> listAll() {
        return books.values().stream()
                .sorted(Comparator.comparing(Book::getId))
                .collect(Collectors.toList());
    }


    public void updateBook(int id, String newTitle, String newAuthor, Integer newYear) throws BookNotFoundException, InvalidBookDataException {