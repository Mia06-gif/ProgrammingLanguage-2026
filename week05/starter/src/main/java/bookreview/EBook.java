package bookreview;

// A digital book.
// Task 2: finish this class. Use PrintedBook, which you wrote in Task 1, as your model.
public class EBook extends Book {
    // TODO: a private field for the megabytes
    private double megabytes;

    public EBook(String title, String author, String genre, int year, double megabytes) {
        super(title, author, genre, year);
        this.megabytes = megabytes;
    }

    // TODO: override format() so that it returns "ebook"
    @Override
    public String format() {
        return "ebook";
    }

    @Override
    public String sizeInfo() {
        return megabytes + "MB";
    }

    // TODO: override sizeInfo() so that it returns for example "1.4 MB"
    public double getMegabytes() {
        return megabytes;
    }

    // Do not forget @Override.
}
