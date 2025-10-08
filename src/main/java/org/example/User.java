package org.example;

import java.util.ArrayList;

public class User {
    String userName;
    String password;
    ArrayList<Book> borrowed_books;

    User(String userName, String password){
        this.userName = userName;
        this.password = password;
        this.borrowed_books = new ArrayList<Book>();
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
}

