package com.Libarary.BookSelf.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Libarary.BookSelf.entity.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long>{
	
	

}
