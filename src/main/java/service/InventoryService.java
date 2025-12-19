package service;

import interfaces.Storable;
import model.Product;
import java.io.*;
import java.util.*;

public class InventoryService implements Storable {

    private List<Product> products = new ArrayList<>();

    public synchronized void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public boolean removeProductByName(String name) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    @Override
    public void saveToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("inventory.dat"))) {
            out.writeObject(products);
            System.out.println("Saved inventory to inventory.dat");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void loadFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("inventory.dat"))) {
            products = (List<Product>) in.readObject();
            System.out.println("Loaded inventory from inventory.dat");
        } catch (Exception e) {
            System.out.println("No previous data found (inventory.dat missing or unreadable).");
        }
    }
}