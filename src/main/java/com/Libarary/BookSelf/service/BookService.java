package com.Libarary.BookSelf.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.Libarary.BookSelf.entity.Book;
import com.Libarary.BookSelf.repo.BookRepo;
import com.Libarary.BookSelfdto.BookDto;

@Service
public class BookService {
	

	private BookRepo bookRepo;

	public BookService(BookRepo bookRepo) {
		this.bookRepo = bookRepo;
	}
	
	public BookDto saveBook(BookDto dto) {
		
		Book book=new Book();
		
		book.setTitle(dto.getTitle());
		book.setAuthor(dto.getAuthor());
		book.setIsbn(dto.getIsbn());
		book.setPublicationYear(dto.getPublicationYear());
		
		Book savedBook =bookRepo.save(book);
		
		return mapToResponseDTO(savedBook);
		
	}

//get all books
	public List<BookDto> getAllBooks() {
		return bookRepo.getAllBooks().stream()
				.map(this::mapToResponseDTO)
				.collect(Collectors.toList());
	}
	 
	
	//get by id
	
	public Optional<BookDto> getById(long id) {
	    return bookRepo.findById(id)
	            .map(book -> {
	                BookDto dto = new BookDto();
	                dto.setId(book.getId());
	                dto.setTitle(book.getTitle());
	                dto.setAuthor(book.getAuthor());
	                dto.setIsbn(book.getIsbn());
	                dto.setPublicationYear(book.getPublicationYear());
	                return dto;
	            });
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
    
    public Boolean deleteBookById(Long id) {
    	if(!bookRepo.existsById(id)) {
    		return false;
    	}
    	
    	bookRepo.deleteById(id);
    	return true;
    }
	
	
}
