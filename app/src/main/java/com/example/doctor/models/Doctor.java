package com.example.doctor.models;

public class Doctor {

    private String name;
    private String specialty;
    private String price;
    private int imageId;
    private float rating;

    public Doctor(String name, String specialty, String price, int imageId, float rating) {
        this.name = name;
        this.specialty = specialty;
        this.price = price;
        this.imageId = imageId;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public String getPrice() {
        return price;
    }

    public int getImageId() {
        return imageId;
    }

    public float getRating() {
        return rating;
    }
}