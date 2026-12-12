/**
 * The Library class. Handles storage, retrieval,
 * and searching of books.
 *
 * @author Gloria Miller
 * @email gloriam@mtu.edu
 *
 * @date 12/12/2026
 */

import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Library {

    private List<Book> books;

    // Default constructor
    public Library() {
        books = new ArrayList<Book>();
    }

    // Constructor accepting a list of books
    public Library(List<Book> books) {
        this.books = new ArrayList<Book>(books);
    }
    public void loadBooks(String filename) {
        try {
            Scanner input = new Scanner(new File(filename));

            int quantity = Integer.parseInt(input.nextLine().trim());

            for (int i = 0; i < quantity; i++) {
                int id = Integer.parseInt(input.nextLine().trim());
                String title = input.nextLine().trim();
                String author = input.nextLine().trim();

                String[] keywordArray = input.nextLine().split(",");
                List<String> keywords = new ArrayList<String>();

                for (String keyword : keywordArray) {
                    keywords.add(keyword.trim());
                }

                Book book = new Book(title, author, id, keywords);
                books.add(book);
            }

            input.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }
        public List<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }
        public void removeBook(Book book) {
        books.remove(book);
    }
        public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }
        public List<String> getAllKeywords() {
        List<String> keywords = new ArrayList<String>();

        for (Book book : books) {
            keywords.addAll(book.getKeywords());
        }

        Set<String> uniqueKeywords = Set.copyOf(keywords);

        return new ArrayList<String>(uniqueKeywords);
    }
        public List<Book> getAllBooksByAuthor(String author) {
        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                results.add(book);
            }
        }

        return results;
    }

        public List<Book> getAllBooksWithKeyword(String keyword) {
        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            for (String word : book.getKeywords()) {
                if (word.equalsIgnoreCase(keyword)) {
                    results.add(book);
                    break;
                }
            }
        }

        return results;
    }
        public List<Book> getAllBooksWithTitleLike(String title) {
        List<Book> results = new ArrayList<Book>();

        for (Book book : books) {
            if (book.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {
                results.add(book);
            }
        }

        return results;
    }
    
}
