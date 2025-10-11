package org.example;

import java.util.ArrayList;

public class Users {
    ArrayList<User> users;

    public Users(){
        users = new ArrayList<User>();
    }

    //Return users data
    public int getUsersListSize(){
        return users.size();
    }

    public User getUser(int index){
        return users.get(index);
    }

    //Users action
    public void addUser(User user){
        users.add(user);
    }

    //Users data check
    public User matchingUser(String user_name, String password){
        for (int i = 0; i < this.getUsersListSize(); i++) {
            if(getUser(i).getUserName().equals(user_name)&&getUser(i).getPassword().equals(password)) return getUser(i);
        }
        return null;
    }



}
