package org.example;

public class LibrarySystem {
    InitializeLibrary library = new InitializeLibrary();
    Catalogue catalogue = library.initializeLibrary();
    Users users = library.initializeUsers();

    User active_user = null;

    public void login(){
        //Print log page later


    }

    public Boolean authenticate_user(String username, String password){
        this.active_user = users.matchingUser(username,password);
        return active_user != null;

    }
}
