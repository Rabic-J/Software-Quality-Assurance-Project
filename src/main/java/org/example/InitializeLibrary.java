package org.example;

public class InitializeLibrary {

    Catalogue catalogue = new Catalogue();
    Users users = new Users();

    public Catalogue initializeLibrary(){
        catalogue.addBook(new Book("Great Gatsby", "F. Scott FitzGerald"));
        catalogue.addBook(new Book("To Kill a Mockingbird", "Harper Lee"));
        catalogue.addBook(new Book("1984", "George Orwell"));
        catalogue.addBook(new Book("Animal Farm", "George Orwell"));
        catalogue.addBook(new Book("To Kill a Mockingbird", "Harper Lee"));
        catalogue.addBook(new Book("1984", "George Orwell"));
        catalogue.addBook(new Book("Brave New World", "Aldous Huxley"));
        catalogue.addBook(new Book("Lord of the Flies", "William Golding"));
        catalogue.addBook(new Book("The Catcher in the Rye", "J.D. Salinger"));
        catalogue.addBook(new Book("The Hobbit", "J.R.R. Tolkien"));
        catalogue.addBook(new Book("The Fellowship of the Ring", "J.R.R. Tolkien"));
        catalogue.addBook(new Book("Pride and Prejudice", "Jane Austen"));
        catalogue.addBook(new Book("Wuthering Heights", "Emily Brontë"));
        catalogue.addBook(new Book("Jane Eyre", "Charlotte Brontë"));
        catalogue.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald"));
        catalogue.addBook(new Book("Moby-Dick", "Herman Melville"));
        catalogue.addBook(new Book("Dracula", "Bram Stoker"));
        catalogue.addBook(new Book("Frankenstein", "Mary Shelley"));
        catalogue.addBook(new Book("The Kite Runner", "Khaled Hosseini"));
        catalogue.addBook(new Book("The Da Vinci Code", "Dan Brown"));

        return catalogue;
    }

    public Users initializeUsers(){
        users.addUser(new User("Myla","1234567"));
        users.addUser(new User("Sherma","1234567"));
        users.addUser(new User("Shakra","1234567"));

        return users;
    }
}
