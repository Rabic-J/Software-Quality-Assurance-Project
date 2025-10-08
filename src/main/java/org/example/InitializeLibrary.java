package org.example;

public class InitializeLibrary {

    Catalogue catalogue = new Catalogue();
    Users users = new Users();

    public Catalogue initializeLibrary(){
        catalogue.addBook(new Book("Great Gatsby", "F. Scott FitzGerald","Available"));
        catalogue.addBook(new Book("To Kill a Mockingbird", "Harper Lee","Available"));
        catalogue.addBook(new Book("1984", "George Orwell","Available"));
        catalogue.addBook(new Book("Animal Farm", "George Orwell","Available"));
        catalogue.addBook(new Book("To Kill a Mockingbird", "Harper Lee","Available"));
        catalogue.addBook(new Book("1984", "George Orwell","Available"));
        catalogue.addBook(new Book("Brave New World", "Aldous Huxley","Available"));
        catalogue.addBook(new Book("Lord of the Flies", "William Golding","Available"));
        catalogue.addBook(new Book("The Catcher in the Rye", "J.D. Salinger","Available"));
        catalogue.addBook(new Book("The Hobbit", "J.R.R. Tolkien","Available"));
        catalogue.addBook(new Book("The Fellowship of the Ring", "J.R.R. Tolkien","Available"));
        catalogue.addBook(new Book("Pride and Prejudice", "Jane Austen","Available"));
        catalogue.addBook(new Book("Wuthering Heights", "Emily Brontë","Available"));
        catalogue.addBook(new Book("Jane Eyre", "Charlotte Brontë","Available"));
        catalogue.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald","Available"));
        catalogue.addBook(new Book("Moby-Dick", "Herman Melville","Available"));
        catalogue.addBook(new Book("Dracula", "Bram Stoker","Available"));
        catalogue.addBook(new Book("Frankenstein", "Mary Shelley","Available"));
        catalogue.addBook(new Book("The Kite Runner", "Khaled Hosseini","Available"));
        catalogue.addBook(new Book("The Da Vinci Code", "Dan Brown","Available"));

        return catalogue;
    }

    public Users initializeUsers(){
        users.addUser(new User("Myla","1234567"));
        users.addUser(new User("Sherma","1234567"));
        users.addUser(new User("Shakra","1234567"));

        return users;
    }
}
