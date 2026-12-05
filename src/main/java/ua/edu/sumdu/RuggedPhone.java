package ua.edu.sumdu;

public class RuggedPhone extends KeypadPhone {
    private String ipRating;
    private double dropResistance;

    public RuggedPhone(String brand, String model, double price, int year, int storage,
                       boolean hasPhysicalButtons, String screenType, String ipRating, double dropResistance) {
        super(brand, model, price, year, storage, hasPhysicalButtons, screenType);
        this.ipRating = ipRating;
        this.dropResistance = dropResistance;
    }

    public String getIpRating() { return ipRating; }
    public void setIpRating(String ipRating) { this.ipRating = ipRating; }

    public double getDropResistance() { return dropResistance; }
    public void setDropResistance(double dropResistance) { this.dropResistance = dropResistance; }

    @Override
    public String toString() {
        return "RuggedPhone [" + super.toString() +
                ", IP Rating='" + ipRating + '\'' +
                ", Drop Resistance=" + dropResistance + "m]";
    }
}