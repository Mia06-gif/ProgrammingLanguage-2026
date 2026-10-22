package week03.src.main;

// One book in the catalog of the Book Review Platform.
// Tasks 2 and 3: finish this class until BookTest is green.
public class Book {
    // Task 3: a static field that holds the id for the next new book, starting at 1
    private static int nextId = 1;
    // Task 2: private fields for id, title, author, genre and year
    private int id;
    private String title;
    private String author;
    private String genre;
    private int year;

    public Book(String title, String author, String genre, int year) {
        // Task 2: store the values in the fields.
        //   A title that is null or blank becomes "Untitled"  (hint: title.isBlank())
        //   Use setYear(year) so the rule for the year lives in one place.
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }
        this.author = author;
        this.genre = genre;
        setYear(year);
        // Task 3: give this book the next id, then increase the static field.
        this.id = nextId;
        nextId++;
    }

    // Task 3: how many books were created so far
    public static int getCreatedCount() {

        return nextId - 1;


    }

    public int getId() {


        return id;


    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // Accepts only years from 1450 to 2100. Anything else is ignored.
    public void setYear(int year) {
        if (year >= 1450 && year <= 2100) {
            this.year = year;
        }
    }

    // true when this book was published before the other book
    public boolean isOlderThan(Book other) {
        return this.year < other.year;
    }

    // Format:  #1 Dune by Frank Herbert (1965), Science fiction
    @Override
    public String toString() {
        return "#" + id + " " + title + " by " + author + " (" + year +") " + genre;
    }
}
