package org.example;

import java.util.ArrayList;

public class User {
    String user_name;
    String password;
    ArrayList<Book> borrowed_books;
    int book_limit;
    ArrayList<Book> holds;

    User(String user_name, String password){
        this.user_name = user_name;
        this.password = password;
        this.borrowed_books = new ArrayList<Book>();
        this.book_limit = 3;
        this.holds = new ArrayList<Book>();
    }

    //Return User Data
    public String getUserName() {
        return user_name;
    }

    public String getPassword() {
        return password;
    }

    public int getBookLimit(){ return book_limit;}

    public ArrayList<Book> getBorrowedBooks() { return borrowed_books; }

    public int getBorrowedBooksSize(){
        return borrowed_books.size();
    }

    public ArrayList<Book> getAvailableHolds(){
        ArrayList<Book> available_holds = new ArrayList<Book>();
        for (Book book : holds) {
            if (book.hold_queue.getFirst() == this) {
                available_holds.add(book);
            }
        }
        return available_holds;
    }

    public int getAvailableHoldsSize(){
        return getAvailableHolds().size();
    }


    //User action
    public boolean validUser(){
        return !user_name.isEmpty() && !password.isEmpty();
    }

    public boolean placeHold(Book book){
        if(borrowed_books.size()<book_limit){
            book.addHold(this);
            holds.add(book);
            return true;
        }
        return false;
    }

    public boolean borrowBook(Book book){
        if(borrowed_books.size()<book_limit && (book.getStatus().equals("Available")) || ((book.getStatus().equals("On Hold") && this == book.getHoldQueueFirst()))) {
            book.checkOut(this);
            borrowed_books.add(book);
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book){
        if(borrowed_books.contains(book)){
            book.checkIn(this);
            borrowed_books.remove(book);
            return true;
        }
        return false;
    }


    //User Data check
    public boolean userHasBook(Book book){
        return this.borrowed_books.contains(book);
    }

    public boolean userHasHold(Book book){
        return this.holds.contains(book);
    }

}

