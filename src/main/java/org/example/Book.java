package org.example;

import java.time.LocalDate;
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
        this.due_date = "--------";
        this.hold_queue = new ArrayList<User>();
    }

    //Return book data
    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getStatus() { return status; }

    public String getDueDate() { return due_date; }

    public ArrayList<User> getHold_queue() { return hold_queue; }

    public User getHoldQueueFirst(){ return hold_queue.getFirst(); }



    //Book action
    public void addHold(User user){ hold_queue.add(user); }

    public void checkOut(User user){
            this.borrower = user;
            this.status = "Checked Out";
            this.due_date = LocalDate.now().plusDays(14).toString();
            if (!hold_queue.isEmpty() && user == getHoldQueueFirst()) {
                hold_queue.removeFirst();
            }

    }

    public void checkIn(User user){
        if(this.hold_queue.isEmpty()) this.status = "Available";
        else this.status = "On Hold";
        this.borrower = null;
        this.due_date = "--------";
    }
}
