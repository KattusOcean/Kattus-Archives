package main.java.com.kattus.app.domain.entities;

public class Book {

    private String ISBN = "";
    private String title = "";
    private String author = "";
    private String genre = "";
    private String date = "";

    public Book(String ISBN) {
        this.ISBN = ISBN;
    }

    public Book(String ISBN, String title, String author, String genre, String date) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.date = date;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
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
        return "ISBN = " + ISBN + " | Title = " + title +  " | Author = " + author +
                " | Genre = " + genre + " | Date = " + date;
    }
}
