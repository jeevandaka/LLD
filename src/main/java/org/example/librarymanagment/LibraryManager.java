package org.example.librarymanagment;

import org.example.librarymanagment.model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LibraryManager {
    private final HashMap<Book, List<BookCopy>> bookStore;
    private final List<Member> memberList;
    private HashMap<Integer, Receipt> receiptHashMap;
    private int receiptId = 0;

    public LibraryManager() {
        bookStore = new HashMap<>();
        memberList = new ArrayList<>();
        receiptHashMap = new HashMap<>();
    }

    public void addBook(Book book){
        bookStore.put(book,new ArrayList<>());
    }
    public void addMember(Member member){
        memberList.add(member);
    }

    public void addBookCopy(Book b, BookCopy bc){
        if(bookStore.containsKey(b)) bookStore.get(b).add(bc);
    }

    public Receipt borrowBook(Member m, Book b, LocalDateTime dt){
        if(!m.canBorrow()) {
            System.out.println("Can't borrow max limit reached");
            return null;
        }
        BookCopy bookCopy = getAvailableBookCopy(b);
        if(bookCopy == null) {
            System.out.println("No book Available");
            return null;
        }

        bookCopy.markBorrowed();
        Receipt receipt = new Receipt(receiptId,bookCopy, dt,m);
        receiptId++;
        m.borrowedBook(receipt);

        receiptHashMap.put(bookCopy.getId(),receipt);

        System.out.println(receipt.getMember().getName() + " Borrowed Book : " + receipt.getBookCopy().getBook().getTitle());

        return receipt;
    }

    public void returnBook(BookCopy bookCopy, LocalDateTime dt, FineStrategy fineStrategy){
        Receipt receipt = receiptHashMap.get(bookCopy.getId());

        int fine = fineStrategy.calculateFine(receipt, dt);
        System.out.println("Applied Fine is : " + fine);

        bookCopy.markAvailable();
        receipt.getMember().returnedBook(receiptId);
        receiptHashMap.remove(receiptId);

        System.out.println("Book " + bookCopy.getBook().getTitle() + " return successfully By : " + receipt.getMember().getName());

        return;
    }

    public BookCopy getAvailableBookCopy(Book b){
        List<BookCopy> copies = bookStore.get(b);
        for(BookCopy copy : copies){
            if(copy.getStatus() == BookCopyStatus.AVAILABLE){
                return copy;
            }
        }
        return null;
    }


}
