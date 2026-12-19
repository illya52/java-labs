package ua.edu.sumdu;

import java.util.ArrayList;
import java.util.UUID;

public class Store {

    private String name;
    private String address;

    private ArrayList<Phone> phones;
    private ArrayList<Integer> quantities;

    public Store(String name, String address) {
        this.name = name;
        this.address = address;
        this.phones = new ArrayList<>();
        this.quantities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public ArrayList<Phone> getPhones() {
        return phones;
    }

    public ArrayList<Integer> getQuantities() {
        return quantities;
    }

    public void addNewPhone(Phone ph, int quantity) {
        if (ph == null) {
            throw new InvalidFieldValueException("Телефон не може бути null.");
        }
        if (quantity <= 0) {
            throw new InvalidFieldValueException("Кількість має бути більшою за 0.");
        }

        int existingIndex = findPhoneIndex(ph);
        if (existingIndex >= 0) {
            int oldQty = quantities.get(existingIndex);
            quantities.set(existingIndex, oldQty + quantity);
            System.out.println("Кількість телефону збільшено: " + oldQty + " -> " + (oldQty + quantity));
        } else {
            phones.add(ph);
            quantities.add(quantity);
            System.out.println("Додано новий телефон. Усього позицій: " + phones.size());
        }
    }

    private int findPhoneIndex(Phone ph) {
        for (int i = 0; i < phones.size(); i++) {
            if (phones.get(i).equals(ph)) {
                return i;
            }
        }
        return -1;
    }

    public ArrayList<Phone> searchByBrand(String brand) {
        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone p = phones.get(i);
            if (p.getBrand().equalsIgnoreCase(brand)) {
                found.add(p);
            }
        }
        return found;
    }

    public ArrayList<Phone> searchByPriceRange(double min, double max) {
        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone p = phones.get(i);
            if (p.getPrice() >= min && p.getPrice() <= max) {
                found.add(p);
            }
        }
        return found;
    }

    public ArrayList<Phone> searchByModelContains(String part) {
        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phones.size(); i++) {
            Phone p = phones.get(i);
            if (p.getModel().toLowerCase().contains(part.toLowerCase())) {
                found.add(p);
            }
        }
        return found;
    }

    public Phone findByUuid(String uuidString) {
        UUID target;
        try {
            target = UUID.fromString(uuidString.trim());
        } catch (IllegalArgumentException e) {
            System.out.println("Некоректний формат UUID: " + uuidString);
            return null;
        }

        for (int i = 0; i < phones.size(); i++) {
            Phone p = phones.get(i);
            if (p.getUuid().equals(target)) {
                return p;
            }
        }
        return null;
    }

    // ==================== UPDATE / DELETE (ЛР17 + ЛР18) ====================

    public boolean update(Phone existingObject, Phone newObject) {
        if (existingObject == null || newObject == null) {
            throw new InvalidFieldValueException("Об'єкт не може бути null.");
        }
        int idx = findPhoneIndex(existingObject);
        if (idx < 0) {
            throw new ObjectNotFoundException("Телефон для оновлення не знайдено.");
        }
        phones.set(idx, newObject);
        return true;
    }

    public boolean delete(Phone existingObject) {
        if (existingObject == null) {
            throw new InvalidFieldValueException("Об'єкт не може бути null.");
        }
        int idx = findPhoneIndex(existingObject);
        if (idx < 0) {
            throw new ObjectNotFoundException("Телефон для видалення не знайдено.");
        }
        phones.remove(idx);
        quantities.remove(idx);
        return true;
    }

    public void showAllPhones() {
        if (phones.isEmpty()) {
            System.out.println("Магазин порожній.");
            return;
        }
        System.out.println("\n=== ТОВАРИ В МАГАЗИНІ " + name + " (" + address + ") ===");
        for (int i = 0; i < phones.size(); i++) {
            System.out.println((i + 1) + ". " + phones.get(i) + " | кількість: " + quantities.get(i));
        }
    }

    public void printSearchResult(ArrayList<Phone> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        System.out.println("Знайдено об'єктів: " + found.size());
        for (int i = 0; i < found.size(); i++) {
            Phone p = found.get(i);
            int idx = findPhoneIndex(p);
            int qty = (idx >= 0) ? quantities.get(idx) : 0;
            System.out.println((i + 1) + ". " + p + " | кількість: " + qty);
        }
    }
}