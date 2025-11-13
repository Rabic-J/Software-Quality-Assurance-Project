package org.example;

import java.util.ArrayList;

public class Catalogue {
    ArrayList<Book> catalogue;

    public Catalogue(){
        catalogue = new ArrayList<Book>();
    }

    //return catalogue data
    public int getCatalogueSize(){
        return catalogue.size();
    }

    public Book getBook(int index){
        return catalogue.get(index);
    }

    public Book getBook(String title) {
        for (Book book : catalogue) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    //Catalogue action
    public void addBook(Book book){
        catalogue.add(book);
    }

    public boolean allAvailable(){
        for (Book book : catalogue) {
            if(!book.getStatus().equals("Available")) return false;
        }
        return true;
    }
}
