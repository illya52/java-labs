package ua.edu.sumdu;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.sql.SQLException;

public class Main {

    private static DatabaseManager databaseManager;
    private static Store store = new Store("ТехноСвіт", "м. Суми, вул. Харківська, 1");
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Помилка: вкажіть шлях до db.properties як аргумент.");
            System.out.println("Приклад: java Main db.properties");
            return;
        }
        databaseManager = new DatabaseManager(args[0]);

        boolean running = true;

        while (running) {
            System.out.println("\n=== ГОЛОВНЕ МЕНЮ ===");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Додати звичайний Phone");
            System.out.println("3. Додати SmartPhone");
            System.out.println("4. Додати KeypadPhone");
            System.out.println("5. Показати всі телефони");
            System.out.println("6. Завантажити з файлу input.txt");
            System.out.println("7. Вивести відсортовану інформацію про всі телефони");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    searchMenu();
                    break;
                case 2:
                    addPhone();
                    break;
                case 3:
                    addSmartPhone();
                    break;
                case 4:
                    addKeypadPhone();
                    break;
                case 5:
                    store.showAllPhones();
                    break;
                case 6:
                    loadFromFile("input.txt");
                    break;
                case 7:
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

        Comparator<Phone> comparator = new Comparator<Phone>() {
            @Override
            public int compare(Phone o1, Phone o2) {
                return o1.getModel().compareToIgnoreCase(o2.getModel());
            }
        };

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

        Comparator<Phone> comparator = new Comparator<Phone>() {
            @Override
            public int compare(Phone o1, Phone o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        };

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

        Comparator<Phone> comparator = new Comparator<Phone>() {
            @Override
            public int compare(Phone o1, Phone o2) {
                int brandCmp = o1.getBrand().compareToIgnoreCase(o2.getBrand());
                if (brandCmp != 0) {
                    return brandCmp;
                }
                return o1.getModel().compareToIgnoreCase(o2.getModel());
            }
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

        Phone p = new ClassicPhone(brand, model, price, year, storage);
        store.addNewPhone(p, quantity);
        if (databaseManager != null) {
            databaseManager.insertPhone(p, quantity);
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

        SmartPhone sp = new SmartPhone(brand, model, price, year, storage, os, screenSize);
        store.addNewPhone(sp, quantity);
        if (databaseManager != null) {
            databaseManager.insertPhone(sp, quantity);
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

        KeypadPhone kp = new KeypadPhone(brand, model, price, year, storage, buttons, screenType);
        store.addNewPhone(kp, quantity);

    }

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
                }
            }
            System.out.println("Завантажено з файлу: " + added + " записів.");
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}