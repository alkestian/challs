package amazonBook;

public class AmazonBook {
    private String title;
    private String author;
    private double price;
    private int pages;
    private int ISBN10;
    private double avgRating;
    private String language;

    public AmazonBook() {}

    public AmazonBook(String title, String author, double price, int pages, int ISBN10, double avgRating, String language) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
        this.ISBN10 = ISBN10;
        this.avgRating = avgRating;
        this.language = language;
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

    public double getPrice() {
        return price;
    }

    public double getAvgRating() {
        return avgRating;
    }
}

