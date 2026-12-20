package org.example.librarymanagment.model;

public class BookCopy {
    private final int id;
    private final Book book;
    private BookCopyStatus status;

    public BookCopy(int id, Book book, BookCopyStatus status) {
        this.id = id;
        this.book = book;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public BookCopyStatus getStatus() {
        return status;
    }

    public void markBorrowed(){
        status = BookCopyStatus.BORROWED;
    }

    public void markAvailable(){
        status = BookCopyStatus.AVAILABLE;
    }

}
