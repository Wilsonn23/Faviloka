package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class KamarHotel {
    private long id;
    private String name;
    private double rating;
    private String location;
    private String imageUrl;
    private List<String> imageUrls;
    private List<Room> rooms;

    public KamarHotel(String name, double rating, String location, String imageUrl,
                      List<String> imageUrls, List<Room> rooms) {
        this.name = name;
        this.rating = rating;
        this.location = location;
        this.imageUrl = imageUrl;
        this.imageUrls = imageUrls;
        this.rooms = rooms;
    }

    public KamarHotel(long id, String name, double rating, String location, String imageUrl) {
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.location = location;
        this.imageUrl = imageUrl;
        this.imageUrls = new ArrayList<>();
        this.rooms = new ArrayList<>();
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public double getRating() { return rating; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
    public List<String> getImageUrls() { return imageUrls; }
    public List<Room> getRooms() { return rooms; }

    public static class Room {
        private String name;
        private int price;
        private String imageUrl;

        public Room(String name, int price, String imageUrl) {
            this.name = name;
            this.price = price;
            this.imageUrl = imageUrl;
        }

        public String getName() { return name; }
        public int getPrice() { return price; }
        public String getImageUrl() { return imageUrl; }
    }
}
