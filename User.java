package com.college;

import java.util.ArrayList;
import java.util.List;

class User implements java.io.Serializable
{
    String username;
    String password;
    List<String> searchHistory = new ArrayList<String>();
    User(String username, String password) 
    {
        this.username = username;
        this.password = password;
    }
}