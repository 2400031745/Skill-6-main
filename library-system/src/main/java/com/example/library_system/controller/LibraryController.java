package com.example.library_system.controller;

import com.example.library_system.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
public class LibraryController {

    private List<Book> books = new ArrayList<>();

    public LibraryController() {
        // Initialize with sample books
        books.add(new Book(1, "The Hobbit", "J.R.R. Tolkien", 15.99));
        books.add(new Book(2, "1984", "George Orwell", 12.50));
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Online Library System!";
    }

    @GetMapping("/count")
    public int count() {
        return books.size();
    }

    @GetMapping("/price")
    public double price() {
        if (!books.isEmpty()) {
            return books.get(0).getPrice(); // Return sample price from the first book
        }
        return 0.0;
    }

    @GetMapping("/books")
    public List<String> booksList() {
        List<String> titles = new ArrayList<>();
        for (Book book : books) {
            titles.add(book.getTitle());
        }
        return titles;
    }

    @GetMapping("/books/{id}")
    public Object getBookById(@PathVariable int id) {
        Optional<Book> book = books.stream().filter(b -> b.getId() == id).findFirst();
        if (book.isPresent()) {
            return book.get();
        }
        return "Book with ID " + id + " not found.";
    }

    @GetMapping("/search")
    public String searchBook(@RequestParam("title") String title) {
        Optional<Book> book = books.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).findFirst();
        if (book.isPresent()) {
            return "Book '" + title + "' was found in the library!";
        }
        return "Book '" + title + "' is not available.";
    }

    @GetMapping("/author/{name}")
    public String getAuthorInfo(@PathVariable("name") String name) {
        return "Books by author " + name + " can be found in our collection.";
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book newBook) {
        books.add(newBook);
        return "Book added successfully! Total books: " + books.size();
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}
