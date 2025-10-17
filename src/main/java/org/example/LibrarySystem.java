package org.example;

import javax.security.auth.login.LoginContext;
import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    Catalogue catalogue= new Catalogue();
    Users users = new Users();
    User active_user = null;
    Boolean power_on;

    //Modify System variables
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

        power_on = true;
    }

    public Boolean authenticateUser(String username, String password){
        this.active_user = users.matchingUser(username,password);
        return active_user != null;

    }

    public void powerOff(){ power_on = false; }

    //Display some text
    public void display(String s){
        System.out.println("-----------------------------------------------------------------------------------");
        System.out.println(s);
    }

    public String loginHeader(){ return "Library System - Login"; }

    public String mainMenu(){ return "Library System - Main Menu\n    0 - Borrow a book\n    1 - Return a book\n    3 - Logout\n    4 - Power Off"; }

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
        return "Borrowed book count: " + active_user.getBorrowedBooksSize()+"\n";
    }

    public String returnBookMenu(){
        StringBuilder display = new StringBuilder("Library System - Return Book Menu | " + borrowBookCount());
        display.append(String.format("  %5s   %-30.30s  %-20.20s  %-9s  %-8s", "Index", "Title", "Author", "Status", "Due Date"));
        for (int i = 0; i < active_user.getBorrowedBooksSize(); i++) {
            Book b = active_user.getBorrowedBooks().get(i);
            display.append(String.format("\n  %5d - %-30.30s  %-20.20s  %-9s  %8s", i, b.getTitle(), b.getAuthor(), b.getStatus(), b.getDueDate()));
        }

        return display.toString();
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
    public String notificationOfAvailableHolds(){
        for (int i = 0; i < active_user.holds.size(); i++) {
            Book hold = active_user.holds.get(i);
            User next_user_in_line = hold.hold_queue.getFirst();
            if (hold.getStatus().equals("Available") && next_user_in_line == active_user){
                return String.format("NOTICE: %s is now available\n",hold.getTitle());
            }
        }
        return "";
    }

    public String notificationOfBookPossession(){ return "Notification: You already have this book checked out"; }

    public String notificationOfBookHold(){ return "Notification: You already have this book on hold"; }

    public String notificationOfFailedLogin(){ return "Notification: User not found, try again"; }

    public String notificationOfNoBookPossession(){ return "Notification: You have currently have no books checked out"; }

    //Run the system
    public void runLogin(Scanner scanner){
        while(power_on){
            display(loginHeader());
            ArrayList<String> login = inputLogin(scanner);
            if(authenticateUser(login.getFirst(), login.getLast())) {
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
                runLogout(scanner);
            }else{
                powerOff();
                break;
            }
        }
    }

    public void runBorrowBookMenu(Scanner scanner){
        while(true){
            display(borrowBookMenu());
            int index = inputIndex(scanner,catalogue.getCatalogueSize()-1);
            Book book = catalogue.getBook(index);
            display(conformationOfSelectedBook(book));
            boolean bool = inputYesNo(scanner);
            if(bool){
                if(active_user.borrowBook(book)) break;
                else{
                    if(active_user.userHasBook(book)) {
                        display(notificationOfBookPossession());
                        inputAnything(scanner);
                    }
                    else if (active_user.userHasHold(book)){
                        display(notificationOfBookHold());
                        inputAnything(scanner);
                    }
                    else{
                        display(conformationOfHoldOffer(book));
                        bool = inputYesNo(scanner);
                        if(bool) active_user.placeHold(book);
                    }
                }
            }
        }

    }

    public void runReturnBookMenu(Scanner scanner){
        if(active_user.getBorrowedBooksSize()==0) {
            display(notificationOfBookPossession());
            inputAnything(scanner);
        }
    }

    public void runLogout(Scanner scanner){
            System.out.println("runLogout: nothing yet");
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
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("y")) return true;
            else if (input.equals("n")) return false;
        }
    }

    public int inputIndex(Scanner scanner, int range){
        while (true) {
            System.out.print("Input (0 - " + range + "): ");
            if (scanner.hasNextInt()) {
                int input = scanner.nextInt();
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

