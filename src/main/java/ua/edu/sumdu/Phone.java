package ua.edu.sumdu;

import java.util.UUID;

public abstract class Phone implements Comparable<Phone>, Identifiable {

    private UUID uuid;
    private String brand;
    private String model;
    private double price;
    private int year;
    private int storage;

    public Phone(String brand, String model, double price, int year, int storage) {
        this.uuid = UUID.randomUUID();
        setBrand(brand);
        setModel(model);
        setPrice(price);
        setYear(year);
        setStorage(storage);
    }

    public Phone(Phone other) {
        this.uuid = UUID.randomUUID();
        this.brand = other.brand;
        this.model = other.model;
        this.price = other.price;
        this.year = other.year;
        this.storage = other.storage;
    }

    @Override
    public UUID getUuid() {
        return uuid;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidFieldValueException("Бренд не може бути порожнім.");
        }
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new InvalidFieldValueException("Модель не може бути порожньою.");
        }
        this.model = model;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new InvalidFieldValueException("Ціна не може бути від'ємною.");
        }
        this.price = price;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1900) {
            throw new InvalidFieldValueException("Невірний рік випуску.");
        }
        this.year = year;
    }

    public int getStorage() {
        return storage;
    }

    public void setStorage(int storage) {
        if (storage < 0) {
            throw new InvalidFieldValueException("Пам'ять не може бути від'ємною.");
        }
        this.storage = storage;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "uuid=" + uuid +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", year=" + year +
                ", storage=" + storage +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Phone phone = (Phone) o;
        return Double.compare(phone.price, price) == 0
                && year == phone.year
                && storage == phone.storage
                && brand.equals(phone.brand)
                && model.equals(phone.model);
    }

    @Override
    public int hashCode() {
        int result = brand.hashCode();
        result = 31 * result + model.hashCode();
        result = 31 * result + Double.hashCode(price);
        result = 31 * result + year;
        result = 31 * result + storage;
        return result;
    }

    @Override
    public int compareTo(Phone other) {
        return this.model.compareToIgnoreCase(other.model);
    }
}