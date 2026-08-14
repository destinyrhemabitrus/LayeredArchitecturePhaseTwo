package ng.ourChemo.data.models;

import java.time.LocalDate;
import java.util.ArrayList;

public class Drug {
    private int id;
    private String name;
    private String brand;
    private double sellingPrice;
    private int quantity;
    private ArrayList<Batch> batches = new ArrayList<Batch>();


    public Drug(String name, String brand, double sellingPrice, int quantity) {
        this.name = name;
        this.brand = brand;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
    }

    public ArrayList<Batch> getBatches() {
        return batches;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return sellingPrice;
    }

    public void setPrice(int price) {
        this.sellingPrice = price;
    }

}
