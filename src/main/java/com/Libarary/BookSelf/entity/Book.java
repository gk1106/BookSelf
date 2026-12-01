package com.Libarary.BookSelf.entity;

import java.sql.Timestamp;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="book")
@Data
@NoArgsConstructor
@ToString
public class Book {
	
	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY)
	@NotBlank(message="id is required")
	private long id;
	
	@NotBlank(message="title is required")
	@Column(nullable = false)
	private String title;
	
	@NotBlank(message="author is required")
	@Column(nullable = false)
	private String author;
	
	@NotBlank(message="isbn is required")
	@Column(nullable = false,unique = true)
	private String isbn;
	
	
	@NotBlank(message="Year is required")
	@Column(nullable = false)
	@PastOrPresent(message="Publication year cannot be in the future")
	private Timestamp publicationYear;


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getAuthor() {
		return author;
	}


	public void setAuthor(String author) {
		this.author = author;
	}


	public String getIsbn() {
		return isbn;
	}


	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}


	public Timestamp getPublicationYear() {
		return publicationYear;
	}


	public void setPublicationYear(Timestamp publicationYear) {
		this.publicationYear = publicationYear;
	}
	
	
	
	
	

}
