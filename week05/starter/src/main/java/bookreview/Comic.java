package bookreview;

public class Comic extends PrintedBook {
    private boolean colour;

    public Comic(String title, String author, String genre, int year, int pages, boolean colour) {
        super(title, author, genre, year, pages);
        this.colour = colour;
    }

    @Override
    public String format() {
        return "Comic";
    }

    @Override
    public String sizeInfo() {

        if (colour) {
            return super.sizeInfo() + ", colour";
        } else
        {
            return super.sizeInfo() + ", black and white";
        }
    }
}
