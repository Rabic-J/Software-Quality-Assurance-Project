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

    Book getBook(int index){
        return catalogue.get(index);
    }

    //Catalogue action
    public void addBook(Book book){
        catalogue.add(book);
    }
}
