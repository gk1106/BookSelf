package com.Libarary.BookSelf.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.Libarary.BookSelf.entity.Book;

@Repository
public interface BookRepo extends CrudRepository<Book, Long>{

    //write getallbooks method to fetch all books from database
    default List<Book> getAllBooks() {
        return findAll();
    }   


	
	

}
