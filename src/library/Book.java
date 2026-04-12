package library;

public class Book {
	static final double MIN_RATING = 1.0;
	static final double MAX_RATING = 5.0;
	static final int ISBN_LOWER_LEN = 10;
	static final int ISBN_UPPER_LEN = 13;
	static final int TEXT_FIELD_MIN_LEN = 1;
	/**
	 * The book's ISBN
	 */
	private String ISBN;
	/**
	 * The autor of the book
	 */
	private String author;
	/**
	 * The title of the book
	 */
	private String title;

	/**
	 * Out of 5 rating for book
	 **/
	private double rating;

	/**
	 * Gets the ISBN number
	 *
	 * @return
	 */
	public String getISBN() {
		return ISBN;
	}

	/**
	 * Sets the ISBN number
	 *
	 * @param iSBN 10 or 13 chars
	 * @throws Exception
	 */
	public void setISBN(String iSBN) {
		if (iSBN.length() == ISBN_LOWER_LEN || iSBN.length() == ISBN_UPPER_LEN) {
			this.ISBN = iSBN;
		} else {
			throw new IllegalArgumentException("ISBN must be 10 or 13 chars exclusively.");
		}
	}

	/**
	 * Get the book's author
	 *
	 * @return
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * Sets the book's author
	 *
	 * @param author
	 */
	public void setAuthor(String author) {
		if (author.length() >= TEXT_FIELD_MIN_LEN) {
			this.author = author;
		} else {
			throw new IllegalArgumentException("Can't be empty.");
		}
	}

	/**
	 * Gets the book's title
	 *
	 * @return
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Sets the books title
	 *
	 * @param title
	 */
	public void setTitle(String title) throws IllegalArgumentException {
		if (title.length() >= TEXT_FIELD_MIN_LEN) {
			this.title = title;
		} else {
			throw new IllegalArgumentException("Can't be empty.");
		}
	}

	public double getRating() {
		return rating;
	}

	public void setRatingDouble(double rating) throws IllegalArgumentException {
		if (rating >= MIN_RATING && rating <= MAX_RATING) {
			this.rating = rating;
		} else {
			throw new IllegalArgumentException(
					String.format("Rating must be between %.2f and %.2f", MIN_RATING, MAX_RATING));
		}
	}

	public void setRatingInt(int rating) {
		this.setRatingDouble((double) rating);
	}

	public Book() {
	}

	public Book(String ISBN, String author, String title, double rating) {
		this.ISBN = ISBN;
		this.author = author;
		this.title = title;
		this.setRatingDouble(rating);
	}
	
	public Book(String ISBN, String author, String title, int rating) {
		this.setISBN(ISBN);
		this.setAuthor(author);
		this.setTitle(title);
		this.setRatingInt(rating);
	}
}
