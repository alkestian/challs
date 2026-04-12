package library;

import static org.junit.jupiter.api.Assertions.*;
import library.Book;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookTest {

	Book book;
	String ISBNValid;
	String ISBNInvalid;
	String AuthorValid;
	String AuthorInvalid;
	String TitleValid;
	String TitleInvalid;
	double ratingDoubleValid;
	double ratingDoubleInvalid;
	int ratingIntValid;
	int ratingIntInvalid;

	@BeforeEach
	void setUp() throws Exception {
		book = new Book();
		ISBNValid = "1234567890";
		ISBNInvalid = "1";
		ratingDoubleValid = 4.0;
		ratingDoubleInvalid = 0.0;
	}

	@Test
	void testSetISBNValid() {
		book.setISBN(ISBNValid);
		assertEquals(book.getISBN(), ISBNValid);
		assertTrue(book.getISBN().length() == Book.ISBN_LOWER_LEN ||  book.getISBN().length() == Book.ISBN_UPPER_LEN);
	}

	@Test
	void testSetISBNInvalid() {
		assertThrows(IllegalArgumentException.class, () -> {
			book.setISBN(ISBNInvalid);
		});
	}

	@Test
	void testSetRatingDoubleValid() {
		book.setRatingDouble(ratingDoubleValid);
		assertTrue(book.getRating() == ratingDoubleValid);
	}

	@Test
	void testSetRatingDoubleInvalid() {
		assertThrows(IllegalArgumentException.class, () -> {
			book.setRatingDouble(ratingDoubleInvalid);
		});

	}

	@Test
	void testSetRatingInt() {
		book.setRatingInt(1);
		assertTrue(book.getRating() == 1.0);
		assertInstanceOf(java.lang.Double.class, book.getRating());
	}

	@Test
	void testBook() {
		Book testBook = new Book();
		assertNotNull(testBook);
	}
	
	@Test
	void testBookInvalid() {
		assertThrows(IllegalArgumentException.class, () -> {
			Book badBook = new Book("", "", "", 1);
		});
	}


}
