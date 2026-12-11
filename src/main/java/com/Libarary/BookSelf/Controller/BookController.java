package com.Libarary.BookSelf.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Libarary.BookSelf.service.BookService;
import com.Libarary.BookSelfdto.BookDto;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1")
public class BookController {
	
	@Autowired
	private BookService bookService;
	
	@PostMapping("/books")
	public ResponseEntity<String> saveBook(@RequestBody @Valid BookDto book) {
	    try {
	        bookService.saveBook(book);
	        return ResponseEntity.status(HttpStatus.CREATED).body("Book saved successfully");
	    } catch (Exception e) {
	        // Ideally, use a logger like log.error("Error saving book", e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                             .body("Failed to save book: " + e.getMessage());
	    }
	}


	@GetMapping("/books")
	public ResponseEntity<List<BookDto>> getAllBooks() {

		try {
			if(bookService.getAllBooks() != null) {
				bookService.getAllBooks();
			}
		} catch (Exception e) {
			System.out.println("error on controller");
		}		
		List<BookDto> books = bookService.getAllBooks();
		return ResponseEntity.ok(books);
		
	}
	
	
	@GetMapping("/books/{id}")
	public ResponseEntity<BookDto> getById(@PathVariable Long id){
		
		return bookService.getById(id)
	            .map(ResponseEntity::ok)
	            .orElseGet(() -> ResponseEntity.notFound().build());
		
		
	}
	
	
	@DeleteMapping("/books")
	public ResponseEntity<Void> deleteBooks(@PathVariable Long id){
		if(BookService.deleteBookById(id)) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
		
	}
	@PutMapping




}
