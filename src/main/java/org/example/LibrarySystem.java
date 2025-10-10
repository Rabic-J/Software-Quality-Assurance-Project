package org.example;

public class LibrarySystem {
    InitializeLibrary library = new InitializeLibrary();
    Catalogue catalogue = library.initializeLibrary();
    Users users = library.initializeUsers();

    User active_user = null;

    public Boolean authenticate_user(String username, String password){
        this.active_user = users.matchingUser(username,password);
        return active_user != null;

    }

    public String notify_user_of_available_holds(){


    return "";
    }
}
