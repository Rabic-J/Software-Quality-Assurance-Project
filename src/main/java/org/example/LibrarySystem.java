package org.example;

public class LibrarySystem {
    Catalogue catalogue= new Catalogue();
    Users users = new Users();
    User active_user = null;

    LibrarySystem(){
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

        users.addUser(new User("Myla","1234567"));
        users.addUser(new User("Sherma","1234567"));
        users.addUser(new User("Shakra","1234567"));
    }

    public Boolean authenticateUser(String username, String password){
        this.active_user = users.matchingUser(username,password);
        return active_user != null;

    }

    public String notifyUserOfAvailableHolds(){
        for (int i = 0; i < active_user.holds.size(); i++) {
            Book hold = active_user.holds.get(i);
            User next_user_in_line = hold.hold_queue.getFirst();
            if (hold.getStatus().equals("Available") && next_user_in_line == active_user){
                return String.format("NOTICE: %s is now available\n",hold.getTitle());
            }
        }
        return "";
    }

    public String mainMenu(){
        return "Library System - Main Menu\n    0 - Borrow a book\n    1 - Return a book\n    3 - Logout";
    }

    public String borrowBookMenu(){
        StringBuilder display = new StringBuilder("Library System - Borrow Book Menu | " + borrowBookCount());
        display.append(String.format("  %5s   %-30.30s  %-20.20s  %-9s  %-8s", "Index", "Title", "Author", "Status", "Due Date"));
        for (int i = 0; i < catalogue.getCatalogueSize(); i++) {
            Book b = catalogue.getBook(i);
            display.append(String.format("\n  %5d - %-30.30s  %-20.20s  %-9s  %8s", i, b.getTitle(), b.getAuthor(), b.getStatus(), b.getDueDate()));
        }

        return display.toString();
    }

    public String borrowBookCount(){
        return "Borrowed book count: " + active_user.getBorrowedBookSize()+"\n";
    }
    public String selectedBookConfirmation(Book book){
        return String.format("Selected: %s by %s",book.getTitle(),book.getAuthor());
    }

    public String holdOffer(Book book){
        return String.format("Confirmation: \"%s\" is unavailable, would you like to place on hold?",book.getTitle());
    }

    public String possessionNotification(){
        return "Notification: You already have this book checked out";
    }

    public String alreadyOnHoldNotification(){
        return "Notification: You already have this book on hold";
    }

}
