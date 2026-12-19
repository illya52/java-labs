package ua.edu.sumdu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    private static Store store = new Store("ТехноСвіт", "м. Суми, вул. Харківська, 1");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== ГОЛОВНЕ МЕНЮ ===");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Показати всі телефони");
            System.out.println("3. Модифікувати телефон");
            System.out.println("4. Видалити телефон");
            System.out.println("5. Додати звичайний Phone");
            System.out.println("6. Додати SmartPhone");
            System.out.println("7. Додати KeypadPhone");
            System.out.println("8. Завантажити з файлу input.txt");
            System.out.println("9. Вивести відсортовану інформацію про всі телефони");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    searchMenu();
                    break;
                case 2:
                    store.showAllPhones();
                    break;
                case 3:
                    modifyPhone();
                    break;
                case 4:
                    deletePhone();
                    break;
                case 5:
                    addPhone();
                    break;
                case 6:
                    addSmartPhone();
                    break;
                case 7:
                    addKeypadPhone();
                    break;
                case 8:
                    loadFromFile("input.txt");
                    break;
                case 9:
                    showSortedPhones();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
        System.out.println("Програма завершена.");
    }

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            String bad = scanner.nextLine();
            System.out.println("Помилка: '" + bad + "' не є числом. Спробуйте ще раз.");
            System.out.print("Ваш вибір: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static void searchMenu() {
        boolean inSearch = true;

        while (inSearch) {
            System.out.println("\n--- ПІДМЕНЮ ПОШУКУ ---");
            System.out.println("1. Пошук за брендом (точний збіг)");
            System.out.println("2. Пошук за діапазоном ціни");
            System.out.println("3. Пошук за моделлю (частковий збіг)");
            System.out.println("4. Пошук за UUID");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    searchByBrand();
                    break;
                case 2:
                    searchByPriceRange();
                    break;
                case 3:
                    searchByModelContains();
                    break;
                case 4:
                    searchByUuid();
                    break;
                case 0:
                    inSearch = false;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void searchByBrand() {
        System.out.print("Введіть бренд: ");
        String brand = scanner.nextLine().trim();
        ArrayList<Phone> found = store.searchByBrand(brand);
        store.printSearchResult(found);
    }

    private static void searchByPriceRange() {
        System.out.print("Мінімальна ціна: ");
        double min = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Максимальна ціна: ");
        double max = scanner.nextDouble();
        scanner.nextLine();
        ArrayList<Phone> found = store.searchByPriceRange(min, max);
        store.printSearchResult(found);
    }

    private static void searchByModelContains() {
        System.out.print("Введіть частину моделі: ");
        String part = scanner.nextLine().trim();
        ArrayList<Phone> found = store.searchByModelContains(part);
        store.printSearchResult(found);
    }

    private static void searchByUuid() {
        System.out.print("Введіть UUID: ");
        String input = scanner.nextLine().trim();
        Phone found = store.findByUuid(input);
        if (found == null) {
            System.out.println("Об'єкт з таким UUID не знайдено (або некоректний формат).");
        } else {
            System.out.println("Знайдено: " + found);
        }
    }

    private static void showSortedPhones() {
        boolean inSort = true;

        while (inSort) {
            System.out.println("\n--- ПІДМЕНЮ СОРТУВАННЯ ---");
            System.out.println("1. Сортувати за моделлю (A-Z)");
            System.out.println("2. Сортувати за ціною (зростання)");
            System.out.println("3. Сортувати за брендом (A-Z), потім за моделлю");
            System.out.println("0. Повернутися в головне меню");
            System.out.print("Ваш вибір: ");

            int sortChoice = readInt();

            switch (sortChoice) {
                case 1:
                    sortByModel();
                    break;
                case 2:
                    sortByPrice();
                    break;
                case 3:
                    sortByBrandThenModel();
                    break;
                case 0:
                    inSort = false;
                    break;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void sortByModel() {
        ArrayList<Phone> list = store.getPhones();
        if (list.isEmpty()) {
            System.out.println("Список порожній — немає що сортувати.");
            return;
        }

        ArrayList<Phone> sorted = new ArrayList<>(list);

        Comparator<Phone> comparator = (o1, o2) -> o1.getModel().compareToIgnoreCase(o2.getModel());

        Collections.sort(sorted, comparator);
        printSortedResult(sorted);
    }

    private static void sortByPrice() {
        ArrayList<Phone> list = store.getPhones();
        if (list.isEmpty()) {
            System.out.println("Список порожній — немає що сортувати.");
            return;
        }

        ArrayList<Phone> sorted = new ArrayList<>(list);

        Comparator<Phone> comparator = (o1, o2) -> Double.compare(o1.getPrice(), o2.getPrice());

        Collections.sort(sorted, comparator);
        printSortedResult(sorted);
    }

    private static void sortByBrandThenModel() {
        ArrayList<Phone> list = store.getPhones();
        if (list.isEmpty()) {
            System.out.println("Список порожній — немає що сортувати.");
            return;
        }

        ArrayList<Phone> sorted = new ArrayList<>(list);

        Comparator<Phone> comparator = (o1, o2) -> {
            int brandCmp = o1.getBrand().compareToIgnoreCase(o2.getBrand());
            if (brandCmp != 0) {
                return brandCmp;
            }
            return o1.getModel().compareToIgnoreCase(o2.getModel());
        };

        Collections.sort(sorted, comparator);
        printSortedResult(sorted);
    }

    private static void printSortedResult(ArrayList<Phone> sorted) {
        ArrayList<Phone> original = store.getPhones();
        System.out.println("\n=== ВІДСОРТОВАНІ ТЕЛЕФОНИ ===");
        for (int i = 0; i < sorted.size(); i++) {
            Phone p = sorted.get(i);
            int idx = original.indexOf(p);
            int qty = (idx >= 0) ? store.getQuantities().get(idx) : 0;
            System.out.println((i + 1) + ". " + p + " | кількість: " + qty);
        }
    }

    // ==================== МОДИФІКАЦІЯ (ЛР17 + ЛР18) ====================

    private static void modifyPhone() {
        ArrayList<Phone> list = store.getPhones();
        if (list.isEmpty()) {
            System.out.println("Колекція порожня — немає що модифікувати.");
            return;
        }

        System.out.println("\n=== СПИСОК ТЕЛЕФОНІВ ===");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i) + " | кількість: " + store.getQuantities().get(i));
        }

        System.out.print("Введіть номер телефону для модифікації (0 — скасувати): ");
        int index = readInt();
        if (index == 0) {
            System.out.println("Скасовано.");
            return;
        }
        if (index < 1 || index > list.size()) {
            System.out.println("Невірний номер.");
            return;
        }

        Phone existing = list.get(index - 1);

        System.out.println("Оберіть поле для зміни:");
        System.out.println("1. Бренд");
        System.out.println("2. Модель");
        System.out.println("3. Ціна");
        System.out.println("4. Рік");
        System.out.println("5. Пам'ять");
        System.out.println("0. Скасувати");
        System.out.print("Ваш вибір: ");
        int fieldChoice = readInt();
        if (fieldChoice == 0) {
            System.out.println("Скасовано.");
            return;
        }

        Phone newPhone = copyPhone(existing);

        try {
            switch (fieldChoice) {
                case 1:
                    System.out.print("Новий бренд: ");
                    newPhone.setBrand(scanner.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Нова модель: ");
                    newPhone.setModel(scanner.nextLine().trim());
                    break;
                case 3:
                    System.out.print("Нова ціна: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    newPhone.setPrice(price);
                    break;
                case 4:
                    System.out.print("Новий рік: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    newPhone.setYear(year);
                    break;
                case 5:
                    System.out.print("Нова пам'ять (ГБ): ");
                    int storage = scanner.nextInt();
                    scanner.nextLine();
                    newPhone.setStorage(storage);
                    break;
                default:
                    System.out.println("Невірний вибір.");
                    return;
            }

            store.update(existing, newPhone);
            System.out.println("Телефон оновлено.");

        } catch (InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (ObjectNotFoundException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    // ==================== ВИДАЛЕННЯ (ЛР17 + ЛР18) ====================

    private static void deletePhone() {
        ArrayList<Phone> list = store.getPhones();
        if (list.isEmpty()) {
            System.out.println("Колекція порожня — немає що видаляти.");
            return;
        }

        System.out.println("\n=== СПИСОК ТЕЛЕФОНІВ ===");
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i) + " | кількість: " + store.getQuantities().get(i));
        }

        System.out.print("Введіть номер телефону для видалення (0 — скасувати): ");
        int index = readInt();
        if (index == 0) {
            System.out.println("Скасовано.");
            return;
        }
        if (index < 1 || index > list.size()) {
            System.out.println("Невірний номер.");
            return;
        }

        Phone existing = list.get(index - 1);

        System.out.print("Підтвердити видалення? (так/ні): ");
        String confirm = scanner.nextLine().trim();
        if (!confirm.equalsIgnoreCase("так")) {
            System.out.println("Скасовано.");
            return;
        }

        try {
            store.delete(existing);
            System.out.println("Телефон видалено.");
        } catch (ObjectNotFoundException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static Phone copyPhone(Phone p) {
        if (p instanceof SmartPhone) {
            SmartPhone sp = (SmartPhone) p;
            return new SmartPhone(sp.getBrand(), sp.getModel(), sp.getPrice(), sp.getYear(), sp.getStorage(), sp.getOs(), sp.getScreenSize());
        } else if (p instanceof KeypadPhone) {
            KeypadPhone kp = (KeypadPhone) p;
            return new KeypadPhone(kp.getBrand(), kp.getModel(), kp.getPrice(), kp.getYear(), kp.getStorage(), kp.isHasPhysicalButtons(), kp.getScreenType());
        } else {
            return new ClassicPhone(p.getBrand(), p.getModel(), p.getPrice(), p.getYear(), p.getStorage());
        }
    }

    // ==================== ДОДАВАННЯ ====================

    private static void addPhone() {
        System.out.print("Бренд: ");
        String brand = scanner.nextLine();
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        System.out.print("Ціна: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Рік: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Пам'ять (ГБ): ");
        int storage = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Кількість: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        try {
            Phone p = new ClassicPhone(brand, model, price, year, storage);
            store.addNewPhone(p, quantity);
        } catch (InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void addSmartPhone() {
        System.out.print("Бренд: ");
        String brand = scanner.nextLine();
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        System.out.print("Ціна: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Рік: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Пам'ять (ГБ): ");
        int storage = scanner.nextInt();
        scanner.nextLine();
        System.out.print("ОС: ");
        String os = scanner.nextLine();
        System.out.print("Розмір екрану (дюйми): ");
        double screenSize = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Кількість: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        try {
            SmartPhone sp = new SmartPhone(brand, model, price, year, storage, os, screenSize);
            store.addNewPhone(sp, quantity);
        } catch (InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void addKeypadPhone() {
        System.out.print("Бренд: ");
        String brand = scanner.nextLine();
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        System.out.print("Ціна: ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Рік: ");
        int year = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Пам'ять (ГБ): ");
        int storage = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Є фізичні кнопки? (true/false): ");
        boolean buttons = scanner.nextBoolean();
        scanner.nextLine();
        System.out.print("Тип екрану: ");
        String screenType = scanner.nextLine();
        System.out.print("Кількість: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        try {
            KeypadPhone kp = new KeypadPhone(brand, model, price, year, storage, buttons, screenType);
            store.addNewPhone(kp, quantity);
        } catch (InvalidFieldValueException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    // ==================== ЗАВАНТАЖЕННЯ З ФАЙЛУ ====================

    private static void loadFromFile(String fileName) {
        int added = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            int lineNumber = 0;
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split(";");
                if (parts.length < 2) {
                    System.out.println("Рядок " + lineNumber + ": невірний формат.");
                    continue;
                }
                String type = parts[0].trim();
                String typeUpper = type.toUpperCase();

                try {
                    if (typeUpper.equals("PHONE")) {
                        if (parts.length < 6) {
                            System.out.println("Рядок " + lineNumber + ": очікується мінімум 6 полів для PHONE.");
                            continue;
                        }
                        String brand = parts[1].trim();
                        String model = parts[2].trim();
                        double price = Double.parseDouble(parts[3].trim());
                        int year = Integer.parseInt(parts[4].trim());
                        int storage = Integer.parseInt(parts[5].trim());
                        int quantity = (parts.length >= 7) ? Integer.parseInt(parts[6].trim()) : 1;
                        store.addNewPhone(new ClassicPhone(brand, model, price, year, storage), quantity);
                        added++;
                    } else if (typeUpper.equals("SMARTPHONE")) {
                        if (parts.length < 8) {
                            System.out.println("Рядок " + lineNumber + ": очікується мінімум 8 полів для SMARTPHONE.");
                            continue;
                        }
                        String brand = parts[1].trim();
                        String model = parts[2].trim();
                        double price = Double.parseDouble(parts[3].trim());
                        int year = Integer.parseInt(parts[4].trim());
                        int storage = Integer.parseInt(parts[5].trim());
                        String os = parts[6].trim();
                        double screenSize = Double.parseDouble(parts[7].trim());
                        int quantity = (parts.length >= 9) ? Integer.parseInt(parts[8].trim()) : 1;
                        store.addNewPhone(new SmartPhone(brand, model, price, year, storage, os, screenSize), quantity);
                        added++;
                    } else if (typeUpper.equals("KEYPADPHONE")) {
                        if (parts.length < 8) {
                            System.out.println("Рядок " + lineNumber + ": очікується мінімум 8 полів для KEYPADPHONE.");
                            continue;
                        }
                        String brand = parts[1].trim();
                        String model = parts[2].trim();
                        double price = Double.parseDouble(parts[3].trim());
                        int year = Integer.parseInt(parts[4].trim());
                        int storage = Integer.parseInt(parts[5].trim());
                        boolean buttons = Boolean.parseBoolean(parts[6].trim());
                        String screenType = parts[7].trim();
                        int quantity = (parts.length >= 9) ? Integer.parseInt(parts[8].trim()) : 1;
                        store.addNewPhone(new KeypadPhone(brand, model, price, year, storage, buttons, screenType), quantity);
                        added++;
                    } else {
                        System.out.println("Рядок " + lineNumber + ": невідомий тип " + type);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Рядок " + lineNumber + ": помилка числа — " + e.getMessage());
                } catch (InvalidFieldValueException e) {
                    System.out.println("Рядок " + lineNumber + ": помилка значення — " + e.getMessage());
                }
            }
            System.out.println("Завантажено з файлу: " + added + " записів.");
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}