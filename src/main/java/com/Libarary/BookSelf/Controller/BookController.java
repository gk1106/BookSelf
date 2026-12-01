package com.Libarary.BookSelf.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
			
			if(book!= null) {
				
				bookService.saveBook(book);
			}
			
			
		} catch (Exception e) {
			System.out.println("error on contollelr");
		}
		
		
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Books saved sucessfully");
	}
	

}
