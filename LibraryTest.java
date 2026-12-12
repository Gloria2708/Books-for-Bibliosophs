public class LibraryTest {

    public static void main(String[] args) {

        Library library = new Library();

        // Test loading books
        library.loadBooks("librarybooks.txt");

        // Test getAllBooks
        System.out.println("Total books:");
        System.out.println(library.getAllBooks().size());

        // Test getBookById
        System.out.println("\nBook with ID 1:");
        Book book = library.getBookById(1);
        System.out.println(book.getTitle());
        System.out.println(book.getAuthor());

        // Test searching by author
        System.out.println("\nBooks by Frank Herbert:");
        for (Book result : library.getAllBooksByAuthor("frank herbert")) {
            System.out.println(result.getTitle());
        }

        // Test searching by keyword
        System.out.println("\nBooks with the keyword Fantasy:");
        for (Book result : library.getAllBooksWithKeyword("fantasy")) {
            System.out.println(result.getTitle());
        }

        // Test searching by title
        System.out.println("\nTitles containing Harry:");
        for (Book result : library.getAllBooksWithTitleLike("harry")) {
            System.out.println(result.getTitle());
        }

        // Test getAllKeywords
        System.out.println("\nAll keywords:");
        System.out.println(library.getAllKeywords());

        // Test removeBook
        library.removeBook(book);

        System.out.println("\nTotal books after removal:");
        System.out.println(library.getAllBooks().size());
    }
}