package ua.edu.sumdu;

public class GamingPhone extends SmartPhone {
    private int coolingFans;
    private boolean hasTriggers;
    public GamingPhone(String brand, String model, double price, int year, int storage,
                       String os, double screenSize, int coolingFans, boolean hasTriggers) {
        super(brand, model, price, year, storage, os, screenSize);
        this.coolingFans = coolingFans;
        this.hasTriggers = hasTriggers;
    }

    public int getCoolingFans() { return coolingFans; }
    public void setCoolingFans(int coolingFans) { this.coolingFans = coolingFans; }

    public boolean isHasTriggers() { return hasTriggers; }
    public void setHasTriggers(boolean hasTriggers) { this.hasTriggers = hasTriggers; }

    @Override
    public String toString() {
        return "GamingPhone [" + super.toString() +
                ", Cooling Fans=" + coolingFans +
                ", Triggers=" + hasTriggers + "]";
    }
}