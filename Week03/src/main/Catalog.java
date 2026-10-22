package week03.src.main;

// Task 5. The first runnable program of the Book Review Platform.
// Optional program argument: a genre, for example  Classic
//
// Expected output when started with the argument Classic:
//   Books on the shelf: 4
//   #1 Dune by Frank Herbert (1965), Science fiction
//   #2 Emma by Jane Austen (1815), Classic
//   #3 Neuromancer by William Gibson (1984), Science fiction
//   #4 Jane Eyre by Charlotte Bronte (1847), Classic
//   Oldest: #2 Emma by Jane Austen (1815), Classic
//   Classic: 2
public class Catalog {
    public static void main(String[] args) {
        Book[] shelf = new Book[6];
        // TODO 1: put the four books from the expected output into the shelf
        shelf[0] = new Book("Dune", "Frank Herbert", "Science Fiction", 1965);
        shelf[1] = new Book("Emma", "Jane Austen", "Classic", 1815);
        shelf[2] = new Book("Neuromancer", "William Gibson", "Science Fiction", 1984);
        shelf[3] = new Book("Harry Potter", "J.K.Rowling", "Fantasy", 1847);
       // TODO 2: print how many books are on the shelf (use CatalogTools)
        System.out.println("Books on the shelf: " + CatalogTools.countBooks(shelf));
        // TODO 3: print every book. Careful: two places are empty
        for (Book book : shelf)
        {
            if (book != null)
            {
                System.out.println(book);
            }
        }
        // TODO 4: print the oldest book
        System.out.println("Oldest: " + CatalogTools.oldest(shelf));
        // TODO 5: if there is a program argument, treat it as a genre and print its count
        if (args.length > 0)
        {
            String genre = args[0];
            System.out.println(genre + ": " + CatalogTools.countByGenre(shelf, genre));
        }
    }
}
