package main.java.com.kattus.app.application.port;

public class BookDTO {
    private final String isbn;
    private final String title;
    private final String author;
    private final String genre;

    public BookDTO(String isbn, String title, String author, String genre) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public String getIsbn() {
        return isbn;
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
}
