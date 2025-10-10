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
        for (int i = 0; i < active_user.holds.size(); i++) {
            Book hold = active_user.holds.get(i);
            User next_user_in_line = hold.hold_queue.getFirst();
            if (hold.getStatus().equals("Available") && next_user_in_line == active_user){
                return hold.getTitle() + " is now available";
            }
        }
    return null;
    }
}
