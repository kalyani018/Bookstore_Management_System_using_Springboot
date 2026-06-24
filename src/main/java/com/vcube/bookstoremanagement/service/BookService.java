package com.vcube.bookstoremanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.bookstoremanagement.Repository.BookRepo;
import com.vcube.bookstoremanagement.exception.ResourceNotFoundException;
import com.vcube.bookstoremanagement.model.Book;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class BookService {

	@Autowired
	private BookRepo bookRepo;

	public List<Book> getAllBooks() {
		return bookRepo.findAll();
	}

	public Book getBookById(Integer id) {
		return bookRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
	}

	public Book addBook(Book book) {
		return bookRepo.save(book);
	}

	public void deleteBook(Integer id) {
		bookRepo.deleteById(id);
	}

	public Book updateBook(Integer id, Book book) {

	    Book existingBook = bookRepo.findById(id)
	            .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));

	    existingBook.setTitle(book.getTitle());
	    existingBook.setAuthor(book.getAuthor());
	    existingBook.setGenre(book.getGenre());
	    existingBook.setPrice(book.getPrice());
	    existingBook.setIsbn(book.getIsbn());
	    existingBook.setDescription(book.getDescription());
	    existingBook.setStockQuantity(book.getStockQuantity());
	    existingBook.setImageUrl(book.getImageUrl());

	    return bookRepo.save(existingBook);
	}

	public Page<Book> searchBooks(String title, Pageable pageable) {
		return bookRepo.findByTitleContaining(title, pageable);
	}

}
