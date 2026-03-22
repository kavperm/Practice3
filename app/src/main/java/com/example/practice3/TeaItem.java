package com.example.practice3;

public class TeaItem {
    private String name;
    private int imageResId;   // идентификатор картинки (drawable)

    public TeaItem(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }
}