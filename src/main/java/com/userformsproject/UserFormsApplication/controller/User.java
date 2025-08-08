package com.userformsproject.UserFormsApplication.controller;

import lombok.Data;

@Data
public class User {

    private String uname;
    private String lname;
    private String emails;
    private String password;


    @Override
    public String toString() {
        return "User{" +
                "uname='" + uname + '\'' +
                ", lname='" + lname + '\'' +
                ", emails='" + emails + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
