package com.bookstore.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.entities.Book;
import com.bookstore.service.BookService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;


@RestController
@RequestMapping("/api/books")
public class BookController {
	
	@Autowired
	public BookService bookService;
	
	@GetMapping
	public ResponseEntity<Page<Book>> getAllBooks(Pageable pageable){
		return ResponseEntity.ok(bookService.getAllBooks(pageable));
	}
	
	@GetMapping("/search")
    public ResponseEntity<Page<Book>> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String category,
            Pageable pageable) {
        return ResponseEntity.ok(bookService.searchBooks(title, author, category, pageable));
    }
	
	@GetMapping("/search/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id){
		return ResponseEntity.ok(bookService.getBookById(id));
	}
	
	@PostMapping("/author/{authorId}")
    public ResponseEntity<Map<String, String>> addBook(@org.springframework.web.bind.annotation.RequestBody Book book, @PathVariable Long authorId) {
		Book savedBook = bookService.addBook(book, authorId);
		Map<String, String> response = new HashMap<>();
	    response.put("message", "Book added successfully with book id : "+savedBook.getId());
	    return ResponseEntity.ok(response);
    }
	
	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(
	        @PathVariable Long id,
	        @org.springframework.web.bind.annotation.RequestBody Book updatedBook
	) {
	    Book savedBook = bookService.updateBook(id, updatedBook);
	    return ResponseEntity.ok(savedBook);
	}
	
	@PatchMapping("/{bookId}/author/{authorId}")
	public ResponseEntity<Book> updateBookAuthor(
	        @PathVariable Long bookId,
	        @PathVariable Long authorId
	) {
	    Book updatedBook = bookService.updateBookAuthor(bookId, authorId);
	    return ResponseEntity.ok(updatedBook);
	}
	
	@PatchMapping("/{bookId}/price")
	public ResponseEntity<Book> updateBookPrice(
	        @PathVariable Long bookId,
	        @RequestParam double price) {
	    Book updatedBook = bookService.updateBookPrice(bookId, price);
	    return ResponseEntity.ok(updatedBook);
	}
	
	@PatchMapping("/{bookId}/quantity")
	public ResponseEntity<Book> updateBookQuantity(
	        @PathVariable Long bookId,
	        @RequestParam int quantity) {
	    Book updatedBook = bookService.updateBookQuantity(bookId, quantity);
	    return ResponseEntity.ok(updatedBook);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, String>> deleteBook(@PathVariable Long id) {
	    bookService.deleteBook(id);
	    Map<String, String> response = new HashMap<>();
	    response.put("message", "Book deleted successfully with id: " + id);
	    return ResponseEntity.ok(response);
	}
}
