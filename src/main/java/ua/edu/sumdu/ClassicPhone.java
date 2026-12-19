package ua.edu.sumdu;

public class ClassicPhone extends Phone {

    public ClassicPhone(String brand, String model, double price, int year, int storage) {
        super(brand, model, price, year, storage);
    }

    @Override
    public String toString() {
        return "ClassicPhone [" + super.toString() + "]";
    }
}