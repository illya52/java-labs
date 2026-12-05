package ua.edu.sumdu;

public class GamingPhone extends SmartPhone {
    private int coolingFans;
    private boolean hasTriggers;
    public GamingPhone(String brand, String model, double price, int year, int storage,
                       String os, double screenSize, boolean hasTriggers) {
        super(brand, model, price, year, storage, os, screenSize);
        this.hasTriggers = hasTriggers;
    }


    public boolean isHasTriggers() { return hasTriggers; }
    public void setHasTriggers(boolean hasTriggers) { this.hasTriggers = hasTriggers; }

    @Override
    public String toString() {
        return "GamingPhone [" + super.toString() +
                ", Triggers=" + hasTriggers + "]";
    }
}