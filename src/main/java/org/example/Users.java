package org.example;

import java.util.ArrayList;

public class Users {
    ArrayList<User> users;

    public Users(){
        users = new ArrayList<User>();
    }

    public void addUser(User user){
        users.add(user);
    }

    public int getUsersListSize(){
        return users.size();
    }

    public User getUser(int index){
        return users.get(index);
    }

    public User matchingUser(String user_name, String password){
        for (int i = 0; i < this.getUsersListSize(); i++) {
            if(getUser(i).getUserName().equals(user_name)&&getUser(i).getPassword().equals(password)) return getUser(i);
        }
        return null;
    }

    public boolean userHasBook(Book book){
        return false;
    }

}
