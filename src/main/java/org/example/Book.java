package org.example;

import jdk.jshell.Snippet;

import java.util.ArrayList;

public class Book {
    String title;
    String author;
    String status;
    User borrower;
    String due_date;
    ArrayList<User> hold_queue;

    Book(String title, String author,String status){
        this.title = title;
        this.author = author;
        this.status = status;
        this.borrower = null;
        this.due_date = null;
        this.hold_queue = new ArrayList<User>();
    }
    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getStatus() { return status; }

    public String getDueDate() { return due_date; }

    public void addHold(User user){ hold_queue.add(user); }

    public Boolean checkOut(User user){
        if(this.status.equals("Available")){
            this.borrower=user;
            this.status = "Checked Out";
            return true;
        }
        return false;

    }
}
