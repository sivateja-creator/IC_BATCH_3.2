package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class BookController {

    @GetMapping("/books")
    public String getAllBooks() {
        return "Displaying all books";
    }

    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Book ID: " + id;
    }

    @GetMapping("/books/search")
    public String searchBookByAuthor(@RequestParam String author) {
        return "Book Author: " + author;
    }

    @PostMapping("/books")
    public String addBook(@RequestBody Book book) {
        return "Book Added Successfully: " + book.getTitle();
    }

    @PutMapping("/books/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book book) {
        return "Book Updated Successfully. ID: " + id + ", Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Price: " + book.getPrice();
    }

    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable int id) {
        return "Book Deleted Successfully. ID: " + id;
    }
}