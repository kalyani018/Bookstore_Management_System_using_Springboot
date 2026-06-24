package com.vcube.bookstoremanagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.bookstoremanagement.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookRepo extends JpaRepository<Book, Integer> {

	Page<Book> findByTitleContaining(String title, Pageable pageable);
}
