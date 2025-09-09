package com.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.entities.Author;
import com.bookstore.exception.NotFoundException;
import com.bookstore.repository.AuthorRepository;

@Service
public class AuthorService {

	@Autowired
	private AuthorRepository authorRepository;

	public List<Author> getAllAuthors(String name) {
		if (name == null || name.isBlank()) {
			return authorRepository.findAll();
		}
		return authorRepository.findByNameContainingIgnoreCaseOrderByNameAsc(name);
	}

	public Author addAuthor(Author author) {
		return authorRepository.save(author);
	}
	
	public Author getAuthorById(Long Id) {
		return authorRepository.findById(Id).orElseThrow( () -> new com.bookstore.exception.NotFoundException("Author not found Error by id: "+Id));
	}
	
	public List<Author> getAuthorByName(String name) {
	    List<Author> authors = authorRepository.findByNameContainingIgnoreCase(name);
	    if (authors.isEmpty()) {
	        throw new NotFoundException("No authors found with name: " + name);
	    }
	    return authors;
	}

	 
	public void deleteAuthor(Long Id) {
		Author existing = getAuthorById(Id);
		authorRepository.delete(existing);
	}
	
	public Author UpdateAuthor(Long id, Author updatedAuthor) {
		Author existing = getAuthorById(id);
		
		existing.setName(updatedAuthor.getName());
		existing.setDateOfBirth(updatedAuthor.getDateOfBirth());
		existing.setBio(updatedAuthor.getBio());
		existing.setNationality(updatedAuthor.getNationality());
		
		return authorRepository.save(existing);
	}
	
	public Author UpdateAuthorBio(Long id, String bio) {
		Author existing = getAuthorById(id);
		existing.setBio(bio);
		return authorRepository.save(existing);
	}

}
