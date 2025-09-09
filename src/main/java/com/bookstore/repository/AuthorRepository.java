package com.bookstore.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookstore.entities.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
	List<Author> findByNameContainingIgnoreCaseOrderByNameAsc(String name);
	List<Author> findByNameContainingIgnoreCase(String name);
	
}
