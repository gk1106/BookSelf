package com.Libarary.BookSelfdto;

import java.sql.Timestamp;
import java.time.Year;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
	@NotBlank(message = "id is required")
	private long id;
	

	   @NotBlank(message = "Title is required")
	    private String title;

	    @NotBlank(message = "Author is required")
	    private String author;

	    @NotBlank(message = "ISBN is required")
	    private String isbn;

	    @NotNull(message = "Publication year is required")
	    @Positive(message = "Publication year must be a positive number")
	    private Timestamp publicationYear;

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

		public Timestamp getPublicationYear() {
			return publicationYear;
		}

		public void setPublicationYear(Timestamp publicationYear) {
			this.publicationYear = publicationYear;
		}
	    
	    
	    
}
