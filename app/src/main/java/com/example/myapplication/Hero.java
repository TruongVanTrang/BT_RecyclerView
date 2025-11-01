package com.example.myapplication;

import java.util.List;
public class Hero {
    private String name;
    private int image;
    private List<String> details;
    public Hero(String name, int image, List<String> details) {
        this.name = name;
        this.image = image;
        this.details = details;
    }
    public String getName() { return name; }
    public int getImage() { return image; }
    public List<String> getDetails() { return details; }
}
