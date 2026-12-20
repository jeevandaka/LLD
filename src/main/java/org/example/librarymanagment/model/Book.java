package org.example.librarymanagment.model;

public class Book {
    private String title;
    private String auther;
    private String subject;

    public Book(String title, String auther, String subject) {
        this.title = title;
        this.auther = auther;
        this.subject = subject;
    }

    public String getTitle() {
        return title;
    }

    public String getAuther() {
        return auther;
    }

    public String getSubject() {
        return subject;
    }
}
