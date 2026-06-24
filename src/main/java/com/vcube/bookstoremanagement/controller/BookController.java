package com.vcube.bookstoremanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.bookstoremanagement.model.Book;
import com.vcube.bookstoremanagement.service.BookService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/books")
public class BookController {

	 @Autowired
	    private BookService bookService;

	    // Get all books
	    @GetMapping
	    public List<Book> getAllBooks() {
	        return bookService.getAllBooks();
	    }

	    // Get book by id
	    @GetMapping("/{id}")
	    public ResponseEntity<Book> getBookById(@PathVariable Integer id) {
	        return ResponseEntity.ok(bookService.getBookById(id));
	    }

	    // Add new book
	    @PreAuthorize("hasRole('ADMIN')")
	    @PostMapping
	    public Book addBook(@RequestBody Book book) {
	        return bookService.addBook(book);
	    }

	    // Update book
	    @PreAuthorize("hasRole('ADMIN')")
	    @PutMapping("/{id}")
	    public Book updateBook(@PathVariable Integer id, @RequestBody Book book) {
	        return bookService.updateBook(id, book);
	    }

	    // Delete book
	    @PreAuthorize("hasRole('ADMIN')")
	    @DeleteMapping("/{id}")
	    public String deleteBook(@PathVariable Integer id) {
	        bookService.deleteBook(id);
	        return "Book deleted successfully";
	    }
	    @GetMapping("/search")
	    public Page<Book> searchBooks(
	            @RequestParam String title,
	            @RequestParam int page,
	            @RequestParam int size) {

	        Pageable pageable = PageRequest.of(page, size);
	        return bookService.searchBooks(title, pageable);
	    }
	   
}
