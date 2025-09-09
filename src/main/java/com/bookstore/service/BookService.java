package com.bookstore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.bookstore.entities.Author;
import com.bookstore.entities.Book;
import com.bookstore.exception.NotFoundException;
import com.bookstore.repository.AuthorRepository;
import com.bookstore.repository.BookRepository;

@Service
public class BookService {

	@Autowired
	private BookRepository bookRepository;

	@Autowired
	private AuthorRepository authorRepository;

	public Page<Book> getAllBooks(Pageable pageable) {
		return bookRepository.findAll(pageable);
	}
	
	public Page<Book> searchBooks(String title, String author, String category, Pageable pageable) {
		
		Specification<Book> spec = (root, query, cb) -> cb.conjunction();
		
        if (title != null && !title.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("title")), "%" + title.toLowerCase() + "%"));
        }

        if (author != null && !author.isBlank()) {
            spec = spec.and((root, query, cb) -> 
                cb.like(cb.lower(root.join("author").get("name")), "%" + author.toLowerCase() + "%"));
        }

        if (category != null && !category.isBlank()) {
            spec = spec.and((root, query, cb) -> cb.like(cb.lower(root.get("category")), "%" + category.toLowerCase() + "%"));
        }

        return bookRepository.findAll(spec, pageable);
    }

	public Book getBookById(Long id) {
		return bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Book not found with id: " + id));
	}

	public Book addBook(Book book, Long authorId) {
		 System.out.println("Received Book JSON: " + book); 
		Author author = authorRepository.findById(authorId)
				.orElseThrow(() -> new NotFoundException("Author not found with id: " + authorId));
		book.setAuthor(author);
		return bookRepository.save(book);
	}
	
	

	public Book updateBook(Long id, Book updatedBook) {
		Book existing = getBookById(id);

		existing.setTitle(updatedBook.getTitle());
		existing.setCategory(updatedBook.getCategory());
		existing.setPrice(updatedBook.getPrice());
		existing.setPublishedDate(updatedBook.getPublishedDate());
		existing.setDescription(updatedBook.getDescription());
		existing.setStockQuantity(updatedBook.getStockQuantity());

		// optional: update author if passed
		if (updatedBook.getAuthor() != null) {
			Author author = authorRepository.findById(updatedBook.getAuthor().getId()).orElseThrow(
					() -> new NotFoundException("Author not found with id: " + updatedBook.getAuthor().getId()));
			existing.setAuthor(author);
		}

		return bookRepository.save(existing);
	}

	public Book updateBookAuthor(Long bookId, Long authorId) {
		// 1️⃣ Get the book
		Book existingBook = getBookById(bookId);

		// 2️⃣ Get the new author
		Author author = authorRepository.findById(authorId)
				.orElseThrow(() -> new NotFoundException("Author not found with id: " + authorId));

		existingBook.setAuthor(author);
		return bookRepository.save(existingBook);
	}

	public Book updateBookPrice(Long bookid, double price) {
		Book existing = getBookById(bookid);

		existing.setPrice(price);
		return bookRepository.save(existing);
	}

	public Book updateBookQuantity(Long bookid, int quantity) {
		Book existing = getBookById(bookid);

		existing.setStockQuantity(quantity);
		return bookRepository.save(existing);
	}

	public void deleteBook(Long id) {
		Book existing = getBookById(id);
		bookRepository.delete(existing);
	}

}
