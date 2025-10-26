package com.college;

import java.util.HashMap;
import java.util.Map;

class Shop implements java.io.Serializable 
{
    String name;
    String address;
    Map<String, Double> inventory = new HashMap<String, Double>();
    Shop(String name, String address) {
        this.name = name;
        this.address = address;
    }
}
