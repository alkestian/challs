package amazonBook;

public class Main {
    void main(String[] args) {
        AmazonBook book = new AmazonBook("Scrotey McBoogerBalls", "Butters Stotch", 69.69, 420, 1, 4.9, "American");

        System.out.printf("Check out %s, the amazing new book by %s!\n", book.getTitle(), book.getAuthor());
        System.out.printf("Get it now while it's only $%.2f!\n", book.getPrice());
        System.out.printf("Fans rate it %.1f/5.0 and say they couldn't NOT throw up!", book.getAvgRating());
    }
}
