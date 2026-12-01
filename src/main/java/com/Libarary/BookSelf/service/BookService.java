package com.Libarary.BookSelf.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Libarary.BookSelf.entity.Book;
import com.Libarary.BookSelf.repo.BookRepo;
import com.Libarary.BookSelfdto.BookDto;

@Service
public class BookService {
	

	@Autowired
	private BookRepo bookRepo;
	
	public BookDto saveBook(BookDto dto) {
		
		Book book=new Book();
		
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		
		Book savedBook =bookRepo.save(book);
		
		return mapToResponseDTO(savedBook);
		
	}
	 
    private BookDto mapToResponseDTO(Book book) {
        BookDto response = new BookDto();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setIsbn(book.getIsbn());
        response.setPublicationYear(book.getPublicationYear());
        return response;
    }
	
	
}
