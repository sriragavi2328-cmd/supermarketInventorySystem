package service;

public class StockUpdater extends Thread {
    private String productName;

    public StockUpdater(String productName) {
        this.productName = productName;
    }

    @Override
    public void run() {
        System.out.println("StockUpdater: updating stock for " + productName);
        try {
            Thread.sleep(2000); // simulate update delay
            System.out.println("StockUpdater: update complete for " + productName);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}