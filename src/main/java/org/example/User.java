package org.example;

public class User {
    String userName;
    String password;

    User(String userName, String password){
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }
    public boolean validUser(){
        return !userName.isEmpty() && !password.isEmpty();
    }
}

