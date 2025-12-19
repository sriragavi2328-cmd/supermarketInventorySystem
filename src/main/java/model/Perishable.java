package model;

public class Perishable extends Product {
    private String expiryDate;

    public Perishable(String name, double price, int quantity, String expiryDate) {
        super(name, price, quantity);
        this.expiryDate = expiryDate;
    }
    
    public String getExpiry(){
        return expiryDate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Expiry Date: " + expiryDate);
    }
}
