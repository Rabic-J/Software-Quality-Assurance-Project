package org.example;

import javax.security.auth.login.LoginContext;
import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    Catalogue catalogue = new Catalogue();
    Users users = new Users();
    User active_user = null;
    Boolean power_on;

    //Modify System variables
    public LibrarySystem(){
        catalogue.addBook(new Book("The Great Gatsby", "F. Scott Fitzgerald", "Available"));
        catalogue.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "Available"));
        catalogue.addBook(new Book("1984", "George Orwell", "Available"));
        catalogue.addBook(new Book("Pride and Prejudice", "Jane Austen", "Available"));
        catalogue.addBook(new Book("The Hobbit", "J.R.R. Tolkien", "Available"));
        catalogue.addBook(new Book("Harry Potter", "J.K. Rowling", "Available"));
        catalogue.addBook(new Book("The Catcher in the Rye", "J.D. Salinger", "Available"));
        catalogue.addBook(new Book("Animal Farm", "George Orwell", "Available"));
        catalogue.addBook(new Book("Lord of the Flies", "William Golding", "Available"));
        catalogue.addBook(new Book("Jane Eyre", "Charlotte Brontë", "Available"));
        catalogue.addBook(new Book("Wuthering Heights", "Emily Brontë", "Available"));
        catalogue.addBook(new Book("Moby Dick", "Herman Melville", "Available"));
        catalogue.addBook(new Book("The Odyssey", "Homer", "Available"));
        catalogue.addBook(new Book("Hamlet", "William Shakespeare", "Available"));
        catalogue.addBook(new Book("War and Peace", "Leo Tolstoy", "Available"));
        catalogue.addBook(new Book("The Divine Comedy", "Dante Alighieri", "Available"));
        catalogue.addBook(new Book("Crime and Punishment", "Fyodor Dostoevsky", "Available"));
        catalogue.addBook(new Book("Don Quixote", "Miguel de Cervantes", "Available"));
        catalogue.addBook(new Book("The Iliad", "Homer", "Available"));
        catalogue.addBook(new Book("Ulysses", "James Joyce", "Available"));

        users.addUser(new User("alice","pass123"));
        users.addUser(new User("bob","pass456"));
        users.addUser(new User("charlie","pass789"));

        power_on = true;
    }

    public Boolean authenticateUser(String username, String password){
        this.active_user = users.matchingUser(username,password);
        return active_user != null;

    }

    public void logout(){
        this.active_user = null;
    }

    public void powerOff(){ power_on = false; }

    //Get System variables
    public int getCatalogueSize() {
        return catalogue.getCatalogueSize();
    }

    public int getUsersSize() {
        return users.getUsersListSize();
    }

    public User getActive_user() {
        return active_user;
    }

    public Catalogue getCatalogue() {
        return catalogue;
    }

    //Display some text
    public void display(String s){
        System.out.println("-----------------------------------------------------------------------------------");
        System.out.println(s);
    }

    public String loginHeader(){ return "Library System - Login"; }

    public String mainMenu(){
        return "Library System - Main Menu\n    0 - Borrow a book\n    1 - Return a book\n    2 - Logout\n    3 - Power Off";
    }

    public String borrowBookMenu(){
        StringBuilder menu = new StringBuilder("Library System - Borrow Book Menu | " + borrowBookCount());
        menu.append(String.format("  %5s   %-30.30s  %-20.20s  %-9s  %-8s", "Index", "Title", "Author", "Status", "Due Date"));
        for (int i = 0; i < catalogue.getCatalogueSize(); i++) {
            Book b = catalogue.getBook(i);
            menu.append(String.format("\n  %5d - %-30.30s  %-20.20s  %-9s  %8s", i, b.getTitle(), b.getAuthor(), b.getStatus(), b.getDueDate()));
        }

        return menu.toString();
    }

    public String borrowBookCount(){
        return "Borrowed book count: " + active_user.getBorrowedBooksSize()+"\n";
    }

    public String returnBookMenu(){

        StringBuilder menu = new StringBuilder("Library System - Return Book Menu | " + borrowBookCount());
        int i = 0;
        menu.append(String.format("  %5s   %-30.30s  %-20.20s  %-9s  %-8s", "Index", "Title", "Author", "Status", "Due Date"));
        for (Book book : active_user.getBorrowedBooks()) {
            menu.append(String.format("\n  %5d - %-30.30s  %-20.20s  %-9s  %8s", i, book.getTitle(), book.getAuthor(), book.getStatus(), book.getDueDate()));
            i=i+1;
        }

        return menu.toString();
    }


    //Conformation messages
    public String conformationOfSelectedBook(Book book){
        return String.format("Confirmation: Selected %s by %s",book.getTitle(),book.getAuthor());
    }

    public String conformationOfHoldOffer(Book book){
        return String.format("Confirmation: \"%s\" is unavailable, would you like to place on hold?",book.getTitle());
    }

    public String conformationOfLogout(){
        return "Confirmation: Logout?";
    }


    //Notifications messages
    public String notificationOfFailedLogin(){ return "Notification:  ERROR - Invalid credentials, try again"; }

    public String notificationOfAvailableHolds(){
        StringBuilder notification = new StringBuilder();
        ArrayList<Book> available_holds = active_user.getAvailableHolds();
        for (Book book : available_holds) {
            notification.append(String.format("Notification: %s is now available", book.getTitle()));
        }
        return notification.toString();
    }

    public String notificationOfBookCheckOut(Book book){ return String.format("Notification: You have checked out \"%s\" due date: %s",book.getTitle(),book.getDueDate()); }

    public String notificationOfBookPossession(){ return "Notification: You already have this book checked out"; }

    public String notificationOfBookHold(){ return "Notification: You already have this book on hold"; }

    public String notificationOfMaxBooks(){ return "Notification: You already reach the limit of the number of book allowed borrowed"; }

    public String notificationOfNoBookPossession(){ return "Notification: You have currently have no books checked out"; }

    public String notificationOfBookReturn(Book book){ return String.format("Notification: You have returned \"%s\"",book.getTitle()); }


    //Run the system
    public void runLogin(Scanner scanner){
        while(power_on){
            display(loginHeader());
            ArrayList<String> login = inputLogin(scanner);
            if(authenticateUser(login.getFirst(), login.getLast())) {
                if(!active_user.getAvailableHolds().isEmpty()){
                    display(notificationOfAvailableHolds());
                    inputAnything(scanner);
                }
                runMainMenu(scanner);
            } else {
                display(notificationOfFailedLogin());
                inputAnything(scanner);
            }
        }
    }

    public void runMainMenu(Scanner scanner){
        while(true){
            display(mainMenu());
            int index = inputIndex(scanner,3);
            if(index == 0){
                runBorrowBookMenu(scanner);
            }else if(index==1){
                runReturnBookMenu(scanner);
            }else if(index==2){
                display(conformationOfLogout());
                if(inputYesNo(scanner)){
                    logout();
                    return;
                }
            }else{
                powerOff();
                return;
            }
        }
    }

    public void runBorrowBookMenu(Scanner scanner){
        display(borrowBookMenu());
        int index = inputIndex(scanner,catalogue.getCatalogueSize()-1);
        Book book = catalogue.getBook(index);
        display(conformationOfSelectedBook(book));
        boolean borrowing = inputYesNo(scanner);
        if(borrowing){
            if(active_user.borrowBook(book)){
                display(notificationOfBookCheckOut(book));
                inputAnything(scanner);
                return;
            }else{
                if(active_user.userHasBook(book)) {
                    display(notificationOfBookPossession());
                    inputAnything(scanner);
                }
                else if (active_user.userHasHold(book)){
                    display(notificationOfBookHold());
                    inputAnything(scanner);
                }
                else if (active_user.getBorrowedBooksSize()>= active_user.getBookLimit()){
                    display(notificationOfMaxBooks());
                    inputAnything(scanner);
                }
                else{
                    display(conformationOfHoldOffer(book));
                    borrowing = inputYesNo(scanner);
                    if(borrowing) active_user.placeHold(book);
                }
            }
        }

    }

    public void runReturnBookMenu(Scanner scanner){
        ArrayList<Book> borrowed_books = active_user.getBorrowedBooks();
        if(!borrowed_books.isEmpty()) {
            display(returnBookMenu());
            int index = inputIndex(scanner, borrowed_books.size() - 1);
            Book book = borrowed_books.get(index);
            display(conformationOfSelectedBook(book));
            boolean returning = inputYesNo(scanner);
            if(returning) {
                active_user.returnBook(book);
                display(notificationOfBookReturn(book));
                inputAnything(scanner);
            }
        }else{
            display(notificationOfNoBookPossession());
            inputAnything(scanner);
        }
    }


    //Input of some form from user
    public ArrayList<String> inputLogin(Scanner scanner){
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        ArrayList<String> login = new ArrayList<>();
        login.add(username);
        login.add(password);

        return login;
    }

    public boolean inputYesNo(Scanner scanner){
        while(true) {
            System.out.print("Input (y/n): ");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("y")){
                return true;
            }
            else if (input.equalsIgnoreCase("n")){
                return false;
            }
        }
    }

    public int inputIndex(Scanner scanner, int range){
        while (true) {
            System.out.print("Input (0 - " + range + "): ");
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
                scanner.nextLine(); //nextInt() doesn't consume \n
                if (input >= 0 && input <= range) {
                    return input;
                }
            } else {
                scanner.next(); // Clear invalid input
            }
        }
    }

    public void inputAnything(Scanner scanner){
        System.out.print("Input (anything): ");
        String input = scanner.nextLine();
    }

}

