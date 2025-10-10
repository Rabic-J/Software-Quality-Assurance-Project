package org.example;

import java.util.ArrayList;

public class User {
    String userName;
    String password;
    ArrayList<Book> borrowed_books;
    int book_limit;
    ArrayList<Book> holds;

    User(String userName, String password){
        this.userName = userName;
        this.password = password;
        this.borrowed_books = new ArrayList<Book>();
        this.book_limit = 3;
        this.holds = new ArrayList<Book>();
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }
    public boolean validUser(){
        return !userName.isEmpty() && !password.isEmpty();
    }
    public int getBorrowedBookSize(){
        return borrowed_books.size();
    }
    public boolean placeHold(Book book){
        if(borrowed_books.size()<book_limit){
            holds.add(book);
            book.addHold(this);
            return true;
        }
        return false;
    }
}

