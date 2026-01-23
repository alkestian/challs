package tablets;

import java.util.ArrayList;

public class Tablet {
    private String manufacturer;
    private String model;
    private double price;
    private boolean android;
    private double size;
    private String notes;

    public Tablet(String manufacturer, String model, double price, boolean android, double size, String notes) {
        this.manufacturer = manufacturer;
        this.model = model;
        this.price = price;
        this.android = android;
        this.size = size;
        this.notes = notes;
    }

    public Tablet() {}

    public String getManufacturer() {
        return this.manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price =  price;
    }

    public boolean isAndroid() {
        return this.android;
    }

    public void setAndroid(boolean android) {
        this.android = android;
    }

    public double getSize() {
        return this.size;
    }

    public void setSize(double size) {
        if (size > 5.0 && size < 21.0) {
            this.size =  size;
        } else {
            System.out.println("Invalid size, phone must be between 5.1 and 20.9");
        }
    }

    public String getNotes() {
        return this.notes;
    }

    public void setNotes(String notes) {
        if (notes.length() > 250) {
          this.notes = notes.substring(0, 250);
        }
    }

    public void allDetails() {
        System.out.println("Tablet Details");
        System.out.println("Manufacturer: " + this.manufacturer);
        System.out.println("Model: " + this.model);
        System.out.println("Price: " + this.price);
        System.out.println("Android: " + this.android);
        System.out.println("Size: " + this.size);
        System.out.println("Notes: " + this.notes);
        System.out.println();
    }

}
