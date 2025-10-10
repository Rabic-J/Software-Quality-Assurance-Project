package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    @DisplayName("Check library catalogue size is 20")
    void RESP_01_test_01(){
        InitializeLibrary library = new InitializeLibrary();
        Catalogue catalogue = library.initializeLibrary();

        int size = catalogue.getCatalogueSize();

        assertEquals(20, size);
    }

    @Test
    @DisplayName("Check library catalogue for valid book - Great Gatsby.")
    void RESP_01_test_02(){

        InitializeLibrary library = new InitializeLibrary();
        Catalogue catalogue = library.initializeLibrary();

        Book book = catalogue.getBook(0);
        String title = book.getTitle();
        assertEquals("Great Gatsby",title);
    }

    @Test
    @DisplayName("Check library User list size is 3")
    void RESP_02_test_01(){

        InitializeLibrary library = new InitializeLibrary();
        Users users = library.initializeUsers();

        int size = users.getUserListSize();
        assertEquals(3, size);
    }
    @Test
    @DisplayName("Check library User list has valid usernames and passwords")
    void RESP_02_test_02(){

        InitializeLibrary library = new InitializeLibrary();
        Users users = library.initializeUsers();
        int size = users.getUserListSize();
        boolean valid = true;
        for (int i = 0; i < size; i++) {
            valid = users.getUser(i).validUser();
        }

        assertTrue(valid);
    }

    @Test
    @DisplayName("Check book statuses are initially set to Available")
    void RESP_03_test_01(){
        InitializeLibrary library = new InitializeLibrary();
        Catalogue catalogue = library.initializeLibrary();

        int size = catalogue.getCatalogueSize();
        boolean valid = true;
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
        InitializeLibrary library = new InitializeLibrary();
        Users users = library.initializeUsers();
        int size = users.getUserListSize();
        boolean valid = true;
        //Test
        for (int i = 0; i < size; i++) {
            if(users.getUser(i).getBorrowedBookSize()!=0){
                valid = false;
                break;
            }
        }
        assertTrue(valid);
    }
    @Test
    @DisplayName("Valid username and password results in session established")
    void RESP_05_test_01(){
        LibrarySystem system = new LibrarySystem();
        boolean valid = system.authenticate_user("Myla","1234567");
        assertTrue(valid);
    }

    @Test
    @DisplayName("If a held book becomes available, user is notified on login")
    void RESP_06_test_01(){
        //Setup
        LibrarySystem system = new LibrarySystem();
        system.authenticate_user("Myla","1234567");
        Book test_book = system.catalogue.getBook(0);
        system.active_user.placeHold(test_book);

        //Test
        boolean valid = !system.notify_user_of_available_holds().isEmpty();

        assertTrue(valid);
    }
    /*
    @Test
    @DisplayName("")
    void RESP_0X_test_0X(){
        LibrarySystem system = new LibrarySystem();
        Users users = system.users;

        assertTrue(true);
    }
    */
}
