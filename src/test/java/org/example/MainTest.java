package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
/*//////////////////////////////////////////////////////////////////
//  Setup
///////////////////////////////////////////////////////////////////*/
    LibrarySystem system;
    Catalogue catalogue;
    Users users;

    @BeforeEach
    void setup(){
        system = new LibrarySystem();
        catalogue = system.catalogue;
        users = system.users;
    }

/*//////////////////////////////////////////////////////////////////
//  UC-01 – User Login
///////////////////////////////////////////////////////////////////*/
    @Test
    @DisplayName("Check library catalogue size is 20")
    void RESP_01_test_01(){
        int size = catalogue.getCatalogueSize();
        assertEquals(20, size);
    }

    @Test
    @DisplayName("Check library catalogue for valid book - Great Gatsby.")
    void RESP_01_test_02(){
        //Setup
        Book book = catalogue.getBook(0);

        //Test
        String title = book.getTitle();
        assertEquals("Great Gatsby",title);
    }

    @Test
    @DisplayName("Check library User list size is 3")
    void RESP_02_test_01(){
        int size = users.getUsersListSize();
        assertEquals(3, size);
    }

    @Test
    @DisplayName("Check library User list has valid usernames and passwords")
    void RESP_02_test_02(){
        //Setup
        int size = users.getUsersListSize();
        boolean valid = true;

        //Test
        for (int i = 0; i < size; i++) {
            valid = users.getUser(i).validUser();
        }
        assertTrue(valid);
    }

    @Test
    @DisplayName("Check book statuses are initially set to Available")
    void RESP_03_test_01(){
        //Setup
        int size = catalogue.getCatalogueSize();
        boolean valid = true;

        //Test
        for (int i = 0; i < size; i++) {
            if(!catalogue.getBook(i).getStatus().equals("Available")){
                valid = false;
                break;
            }
        }
        assertTrue(valid);
    }

    @Test
    @DisplayName("Check all borrower accounts have zero borrowed books initially")
    void RESP_04_test_01(){
        //Setup
        int size = users.getUsersListSize();
        boolean valid = true;

        //Test
        for (int i = 0; i < size; i++) {
            if(users.getUser(i).getBorrowedBooksSize()!=0){
                valid = false;
                break;
            }
        }
        assertTrue(valid);
    }

    @Test
    @DisplayName("Valid username and password results in session established")
    void RESP_05_test_01(){
        boolean valid = system.authenticateUser("Myla","1234567");
        assertTrue(valid);
    }

    @Test
    @DisplayName("If a held book becomes available, user is notified on login")
    void RESP_06_test_01(){
        //Setup
        system.authenticateUser("Myla","1234567");
        Book test_book = system.catalogue.getBook(0);
        system.active_user.placeHold(test_book);
        String display = system.notificationOfAvailableHolds();

        //Test
        boolean valid = !display.isEmpty();

        assertTrue(valid);
    }

    @Test
    @DisplayName("Display system menu with borrow, return, and logout options")
    void RESP_07_test_01() {
        //Setup
        system.authenticateUser("Myla", "1234567");
        String display = system.mainMenu();

        //Test
        boolean valid = display.contains("Library System - Main Menu\n    0 - Borrow a book\n    1 - Return a book\n    2 - Logout\n    3 - Power Off");
        assertTrue(valid);
    }

/*//////////////////////////////////////////////////////////////////
//  UC-02 – Borrow Book
///////////////////////////////////////////////////////////////////*/

    @Test
    @DisplayName("Check correct count of borrowed books is shown")
    void RESP_08_test_01() {
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        String display = system.borrowBookCount();

        //Test
        boolean valid = display.contains(Integer.toString(active_user.getBorrowedBooksSize()));
        assertTrue(valid);
    }

    @Test
    @DisplayName("Display full book collection")
    void RESP_09_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        String display = system.borrowBookMenu();

        //Test
        boolean valid = display.contains("0 - Great Gatsby                    F. Scott FitzGerald   Available  --------")&&
                        display.contains("19 - The Da Vinci Code               Dan Brown             Available  --------");
        assertTrue(valid);
    }

    @Test
    @DisplayName("Selected book is correctly displayed for confirmation")
    void RESP_10_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        Book book = catalogue.getBook(0);
        String display = system.conformationOfSelectedBook(book);

        //Test
        assertEquals("Confirmation: Selected Great Gatsby by F. Scott FitzGerald",display);
    }

    @Test
    @DisplayName("System provides borrowing confirmation with due date")
    void RESP_10_test_02(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);
        active_user.borrowBook(book);
        String display = system.notificationOfBookCheckOut(book);
        String due_date = LocalDate.now().plusDays(14).toString();

        //Test
        assertEquals("Notification: You have checked out \"Great Gatsby\" due date: "+due_date,display);
    }


    @Test
    @DisplayName("System prevents borrowing if book is checked out or on hold")
    void RESP_11_test_01(){
        //Setup
        Book book1 = catalogue.getBook(0);
        Book book2 = catalogue.getBook(1);

        system.authenticateUser("Myla", "1234567");
        system.active_user.borrowBook(book1);
        system.active_user.borrowBook(book2);

        system.authenticateUser("Sherma", "1234567");
        system.active_user.placeHold(book2);

        system.authenticateUser("Myla", "1234567");
        system.active_user.returnBook(book2);

        system.authenticateUser("Shakra", "1234567");
        //Test
        assertFalse(system.active_user.borrowBook(book1));
        assertFalse(system.active_user.borrowBook(book2));
    }

    @Test
    @DisplayName("allow borrowing if On Hold and first in hold queue")
    void RESP_11_test_02() {
        //Setup
        system.authenticateUser("Myla", "1234567");
        Book book = catalogue.getBook(0);
        system.active_user.borrowBook(book);

        system.authenticateUser("Sherma", "1234567");
        system.active_user.placeHold(book);

        system.authenticateUser("Myla", "1234567");
        system.active_user.returnBook(book);

        system.authenticateUser("Sherma", "1234567");
        //Test
        assertTrue(system.active_user.borrowBook(book));
    }

    @Test
    @DisplayName("Borrowing denied if borrower has 3 books")
    void RESP_12_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);
        Book book1 = catalogue.getBook(1);
        Book book2 = catalogue.getBook(2);
        Book book3 = catalogue.getBook(3);
        active_user.borrowed_books.add(book1);
        active_user.borrowed_books.add(book2);
        active_user.borrowed_books.add(book3);

        //Test
        assertFalse(active_user.borrowBook(book));
    }

    @Test
    @DisplayName("Due date is 14 days from current date")
    void RESP_13_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);
        String due_date = LocalDate.now().plusDays(14).toString();
        active_user.borrowBook(book);

        //Test
        assertEquals(due_date,book.getDueDate());
    }

    @Test
    @DisplayName("Hold Offer correctly displayed")
    void RESP_14_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);

        //Test
        assertEquals("Confirmation: \"Great Gatsby\" is unavailable, would you like to place on hold?", system.conformationOfHoldOffer(book));
    }

    @Test
    @DisplayName("Book already in possession notification correctly displayed")
    void RESP_14_test_02(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);

        //Test
        assertEquals("Notification: You already have this book checked out", system.notificationOfBookPossession());
    }

    @Test
    @DisplayName("Book already on hold notification correctly displayed")
    void RESP_14_test_03(){
        //Test
        assertEquals("Notification: You already have this book on hold", system.notificationOfBookHold());
    }

    @Test
    @DisplayName("borrowing confirmation with due date notification correctly displayed")
    void RESP_14_test_04(){
        //Test
        assertEquals("Notification: You already have this book on hold", system.notificationOfBookHold());
    }

    @Test
    @DisplayName("User already has book checked out")
    void RESP_15_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);
        active_user.borrowed_books.add(book);

        //Test
        assertTrue(active_user.userHasBook(book));
    }

    @Test
    @DisplayName("User already has book on hold")
    void RESP_15_test_02(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book = catalogue.getBook(0);
        active_user.holds.add(book);

        //Test
        assertTrue(active_user.userHasHold(book));
    }

/*//////////////////////////////////////////////////////////////////
//  UC-03 – Return Book
///////////////////////////////////////////////////////////////////*/

    @Test
    @DisplayName("Display return books menu, with borrowed books")
    void RESP_16_test_01() {
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book1 = catalogue.getBook(1);
        Book book2 = catalogue.getBook(2);
        Book book3 = catalogue.getBook(3);
        active_user.borrowed_books.add(book1);
        active_user.borrowed_books.add(book2);
        active_user.borrowed_books.add(book3);

        String display = system.returnBookMenu();

        //Test
        boolean valid = !display.isEmpty();
        assertTrue(valid);

    }

    @Test
    @DisplayName("Book status changes to “Available” after return")
    void RESP_017_test_01(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book1 = catalogue.getBook(1);
        active_user.borrowBook(book1);

        //Test
        active_user.returnBook(book1);
        assertEquals("Available",book1.status);
    }

    @Test
    @DisplayName("Book removed from borrower’s account")
    void RESP_017_test_02(){
        //Setup
        system.authenticateUser("Myla", "1234567");
        User active_user = system.active_user;
        Book book1 = catalogue.getBook(1);
        active_user.borrowBook(book1);

        //Test
        active_user.returnBook(book1);
        assertEquals(0,active_user.getBorrowedBooksSize());
    }

    @Test
    @DisplayName("Book status changes to “On Hold” if hold exists")
    void RESP_18_test_01(){
        //Setup
        Book book = catalogue.getBook(0);
        system.users.getUser(0).borrowBook(book);
        system.users.getUser(0).placeHold(book);

        //Test
        system.users.getUser(0).returnBook(book);
        assertEquals("On Hold",book.status);
    }

    @Test
    @DisplayName("No books in possession notification correctly displayed")
    void RESP_19_test_01(){
        //Test
        assertEquals("Notification: You have currently have no books checked out", system.notificationOfNoBookPossession());
    }

/*//////////////////////////////////////////////////////////////////
//  UC-04 – Logout
///////////////////////////////////////////////////////////////////*/
    @Test
    @DisplayName("Logout confirmation prompt is shown")
    void RESP_20_test_01(){
        //Test
        assertEquals("Confirmation: Logout?", system.conformationOfLogout());
    }

/*//////////////////////////////////////////////////////////////////
//  Acceptance Testing
///////////////////////////////////////////////////////////////////*/
    @Test
    @DisplayName("A-TEST-01: \"Multi-User Borrow and Return with Availability Validated\"")
    void A_TEST_01(){

        assertEquals("Available", catalogue.getBook(0).getStatus());

        //User1 logs in, borrows "The Great Gatsby",User1 logs out
        try {
        Scanner scanner = new Scanner("Myla\n1234567\n0\n0\ny\n2\ny");
        system.runLogin(scanner);
        fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertEquals("Checked Out", catalogue.getBook(0).getStatus());
        }

        //User2 logs in, sees book checked out, User2 logs out
        try {
        Scanner scanner = new Scanner("Sherma\n1234567\n0\n0\ny\nn\n2\ny");
        system.runLogin(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertEquals("Checked Out", catalogue.getBook(0).getStatus());
        }

        //User1 logs back in, returns book, User1 logs out
        try {
        Scanner scanner = new Scanner("Myla\n1234567\n1\n0\ny\n\n2\ny");
        system.runLogin(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertEquals("Available", catalogue.getBook(0).getStatus());
        }

        //User2 logs in, User2 sees book available again.
        try {
            Scanner scanner = new Scanner("Sherma\n1234567\n0\n0\nn\n2\ny");
            system.runLogin(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertEquals("Available", catalogue.getBook(0).getStatus());
        }
    }

    @Test
    @DisplayName("A-TEST-02: \"Initialization and Authentication with Error Handling\"")
    void A_TEST_02(){
        //set up
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
        boolean valid = outputStreamCaptor.toString().trim().contains("Library System - Main Menu");


        //System starts with 20 books
        int size = catalogue.getCatalogueSize();
        assertEquals(20, size);

        //and 3 borrower accounts
        size = users.getUsersListSize();
        assertEquals(3, size);

        //valid login succeeds and displays menu options and logouts
        try {
            Scanner scanner = new Scanner("Myla\n1234567\n2\ny");
            system.runLogin(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertTrue(outputStreamCaptor.toString().trim().contains(system.mainMenu()));
        }


        //Another user enters invalid credentials, rejected with error message and retry prompt
        try {
            Scanner scanner = new Scanner("Thomas\n545hdf\nj");
            system.runLogin(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertTrue(outputStreamCaptor.toString().trim().contains(system.notificationOfFailedLogin()));
        }
    }


}
/*
        Scanner scanner = new Scanner("");
        PrintStream originalOut = System.out;
        ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));

        //Test
        try {
            system.runMainMenu(scanner);
            fail("Expected NoSuchElementException to be thrown");
        } catch (NoSuchElementException e) {
            // This is expected as login is expecting input
        } finally {
            assertTrue(valid);
        }
 */