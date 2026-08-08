package com.example.refugeecampmanagement;

import java.io.Serializable;

public class UserSignUp extends User implements Serializable{


    public UserSignUp(int userID, String name, String password, String email) {
        super(userID, name, password, email);
    }
    public UserSignUp() {

    }

    @Override
    public String toString() {
        return "UserSignUp{" +
                "userID=" + userID +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
