package edu.microservice.tahilSystem;

public class Grain {
    private String name;
    private double index;
    private double price;
    private String imagePath;
    private String description;

    public Grain(String name, double index, double price, String imagePath, String description) {
        this.name = name;
        this.index = index;
        this.price = price;
        this.imagePath = imagePath;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public double getIndex() {
        return index;
    }

    public double getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }

    public String getDescription() {
        return description;
    }
}
