package com.bookstore.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;

import com.bookstore.entities.Author;
import com.bookstore.service.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
	
	@Autowired
	private AuthorService authorService;
	
	@PostMapping
	public ResponseEntity<Map<String, String>> addAuthor(@RequestBody Author author) {
        Author saved = authorService.addAuthor(author);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Author added successfully with id: " + saved.getId());
        return ResponseEntity.ok(response);
    }
	
	@GetMapping
    public ResponseEntity<List<Author>> getAllAuthors(@RequestParam(required = false) String name) {
        return ResponseEntity.ok(authorService.getAllAuthors(name));
    }
	
	@GetMapping("/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }
	
	@GetMapping("/search")
    public ResponseEntity<List<Author>> getAuthorByName(@RequestParam String name) {
        return ResponseEntity.ok(authorService.getAuthorByName(name));
    }
	
	@PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateAuthor(@PathVariable Long id, @RequestBody Author author) {
        authorService.UpdateAuthor(id, author);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Author updated successfully with id: " + id);
        return ResponseEntity.ok(response);
    }
	
	@DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Author successfully deleted with id: "+id);
        return ResponseEntity.ok(response);
    }

}
