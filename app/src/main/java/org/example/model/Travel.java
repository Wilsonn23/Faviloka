package org.example.model;

public class Travel {
    private String name;
    private double rating;
    private String location;
    private String imageUrl;

    public Travel(String name, double rating, String location, String imageUrl) {
        this.name = name;
        this.rating = rating;
        this.location = location;
        this.imageUrl = imageUrl;
    }

    public String getName() { return name; }
    public double getRating() { return rating; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
}

