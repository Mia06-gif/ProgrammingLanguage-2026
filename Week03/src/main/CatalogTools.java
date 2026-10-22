package week03.src.main;

// Helper methods that work on a shelf: an array of books in which some places may be empty (null).
// Task 4: make CatalogToolsTest green.
public class CatalogTools {

    // How many places of the shelf hold a book.
    public static int countBooks(Book[] shelf) {
        int count = 0;
        for (Book book : shelf) {// TODO
            if (book != null) {
                count++;
            }
        }
        return count;
    }

    // The book with the smallest year. null when the shelf holds no book.
    public static Book oldest(Book[] shelf) {
        Book oldest = null;
        for (Book book : shelf) {
            if (book != null && (oldest == null || book.getYear() < oldest.getYear())) {
                oldest = book;
            }
        }
        return oldest;
    }

    // How many books have this genre. Upper and lower case do not matter.
    public static int countByGenre(Book[] shelf, String genre) {
        int count = 0;
        for (Book book : shelf)
        {
            if (book != null && book.getGenre() != null)
            {
                count++;
            }
        }
        return count;
    }

    // Stretch: a NEW array that holds all books of the shelf, without empty places,
    // sorted by year, oldest first. The shelf itself stays unchanged.
    public static Book[] sortedByYear(Book[] shelf) {
        Book[] result = new Book[countBooks(shelf)];
        int index = 0;
        for (Book book : shelf) {
            if (book != null)
            {
                result[index] = book;
                index++;
            }
        }

        for (int i = 1; i < result.length; i++)
        {
            Book current = result[i];
            int j = i - 1;
            while (j >= 0 && result[j].getYear() > current.getYear())
            {
                result[j+1] = result[j];
                j--;
            }
            result[j + 1] = current;
        }
        return result;
    }
}
