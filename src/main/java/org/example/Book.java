package org.example;

public class Book {
    String title;
    String author;
    String status;

    Book(String title, String author,String status){
        this.title = title;
        this.author = author;
        this.status = status;
    }
    public String getTitle(){
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getStatus() {
        return status;
    }
}
