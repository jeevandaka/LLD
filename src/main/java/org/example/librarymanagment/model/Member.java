package org.example.librarymanagment.model;

import java.util.HashMap;
import java.util.List;

public class Member {
    private final int id;
    private final String name;
    private final int maxLimit;
    private final HashMap<Integer,Receipt> receiptMap;

    public Member(int id, String name, int maxLimit) {
        this.id = id;
        this.name = name;
        this.maxLimit = maxLimit;
        receiptMap = new HashMap<>();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxLimit() {
        return maxLimit;
    }

    public boolean canBorrow(){
        return receiptMap.size() < maxLimit;
    }

    public void borrowedBook(Receipt receipt){
        receiptMap.put(receipt.getId(),receipt);
    }

    public void returnedBook(int receiptId){
        receiptMap.remove(receiptId);
    }

    public int numberOfBooksBorrowed(){
        return receiptMap.size();
    }

    public int noOfBooksCanBorrow(){
        return maxLimit - receiptMap.size();
    }
}
