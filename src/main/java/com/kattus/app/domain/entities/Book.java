package main.java.com.kattus.app.domain.entities;

public class Book {

    private String isbn;
    private String title;
    private String author = "Unknown";
    private String genre = "Unknown";
    private String date = "Unknown";

    public Book() {
    }

    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    public Book(String isbn, String title, String author, String genre, String date) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.date = date;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "ISBN = " + isbn + " | Title = " + title +  " | Author = " + author +
                " | Genre = " + genre + " | Date = " + date;
    }
}
