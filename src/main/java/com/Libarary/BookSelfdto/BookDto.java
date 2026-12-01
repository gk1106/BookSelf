package com.Libarary.BookSelfdto;


import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
	
	private Long id;
	

	   @NotBlank(message = "Title is required")
	    private String title;

	    @NotBlank(message = "Author is required")
	    private String author;

	    @NotBlank(message = "ISBN is required")
	    private String isbn;

	   
	    @NotNull(message = "Publication year is required")
	    @Min(value = 1000, message = "Enter a valid year")
	    @Max(value = 2026, message = "Publication year cannot be in the future")
	    private Long publicationYear;

//	    @AssertTrue(message = "Publication year cannot be in the future")
//	    public boolean isValidPublicationYear() {
//	        if (publicationYear == null) {
//	            return true;
//	        }
//	        return publicationYear <= Year.now().getValue();
//	    }

	    
	    
		public String getTitle() {
			return title;
		}

		public long getId() {
			return id;
		}

		public void setId(long id) {
			this.id = id;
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
