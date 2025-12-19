package model;
import java.io.Serializable;

public class Product implements Serializable {
    protected String name;
    protected double price;
    protected int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public String getName()
    {
        return name;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Price: " + price + ", Quantity: " + quantity);
    }
}