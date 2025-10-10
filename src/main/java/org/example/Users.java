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

    public int getUserListSize(){
        return users.size();
    }

    public User getUser(int index){
        return users.get(index);
    }

    public User matchingUser(String username, String password){
        for (int i = 0; i < this.getUserListSize(); i++) {
            if(getUser(i).getUserName().equals(username)&&getUser(i).getPassword().equals(password)) return getUser(i);
        }
        return null;
    }

}
