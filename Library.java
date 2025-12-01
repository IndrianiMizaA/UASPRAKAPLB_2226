import java.util.*;

public class Library {

    private static Library instance;   // Singleton instance
    private List<String> books;

    private Library() {                // private constructor
        books = new ArrayList<>();
    }

    public static Library getInstance() { 
        if (instance == null) {
            instance = new Library();
        }
        return instance;
    }

    public void addBook(String title) {
        books.add(title);
    }

    public void viewBooks() {
        System.out.println("Koleksi Buku:");
        if (books.isEmpty()) {
            System.out.println("Tidak ada buku dalam koleksi.");
        } else {
            books.forEach(book -> System.out.println("- " + book));
        }
    }

    public boolean borrowBook(String title) {
        return books.remove(title);
    }

    public void returnBook(String title) {
        books.add(title);
    }
}