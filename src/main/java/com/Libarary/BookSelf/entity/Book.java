package com.Libarary.BookSelf.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name="book")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Book {
	
	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="title is required")
	@Column(nullable = false)
	private String title;
	
	@NotBlank(message="author is required")
	@Column(nullable = false)
	private String author;
	
	@NotBlank(message="isbn is required")
	@Column(nullable = false,unique = true)
	private String isbn;
	
	
	
	 @NotNull(message = "Publication year is required")
	    @Min(value = 1000, message = "Enter a valid year")
	    @Max(value = 2026, message = "Publication year cannot be in the future")
	    @Column(nullable = false)
	    private Long publicationYear;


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


	public Long getPublicationYear() {
		return publicationYear;
	}


	public void setPublicationYear(Long publicationYear) {
		this.publicationYear = publicationYear;
	}
	
	
	
	
	

}
