package org.example.librarymanagment.model;

import java.time.LocalDateTime;

public class Receipt {
    private final int id;
    private final BookCopy bookCopy;
    private final LocalDateTime dueDate;
    private final Member member;

    public Receipt(int id, BookCopy bookCopy, LocalDateTime dueDate, Member member) {
        this.id = id;
        this.bookCopy = bookCopy;
        this.dueDate = dueDate;
        this.member = member;
    }

    public int getId() {
        return id;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public Member getMember() {
        return member;
    }
}
