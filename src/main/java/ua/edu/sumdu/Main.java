package ua.edu.sumdu;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Phone> phoneList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== ГОЛОВНЕ МЕНЮ ===");
            System.out.println("1. Пошук об'єкта");
            System.out.println("2. Додати звичайний Phone");
            System.out.println("3. Додати SmartPhone");
            System.out.println("4. Додати KeypadPhone");
            System.out.println("5. Показати всі телефони");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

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
                    showAllPhones();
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


    private static void searchMenu() {
        boolean inSearch = true;

        while (inSearch) {
            System.out.println("\n--- ПІДМЕНЮ ПОШУКУ ---");
            System.out.println("1. Пошук за брендом (точний збіг)");
            System.out.println("2. Пошук за діапазоном ціни");
            System.out.println("3. Пошук за моделлю (частковий збіг)");
            System.out.println("0. Повернутися до головного меню");
            System.out.print("Ваш вибір: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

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

        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phoneList.size(); i++) {
            Phone p = phoneList.get(i);
            if (p.getBrand().equalsIgnoreCase(brand)) {
                found.add(p);
            }
        }
        printSearchResult(found);
    }

    private static void searchByPriceRange() {
        System.out.print("Мінімальна ціна: ");
        double min = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Максимальна ціна: ");
        double max = scanner.nextDouble();
        scanner.nextLine();

        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phoneList.size(); i++) {
            Phone p = phoneList.get(i);
            if (p.getPrice() >= min && p.getPrice() <= max) {
                found.add(p);
            }
        }
        printSearchResult(found);
    }

    private static void searchByModelContains() {
        System.out.print("Введіть частину моделі: ");
        String part = scanner.nextLine().trim().toLowerCase();

        ArrayList<Phone> found = new ArrayList<>();
        for (int i = 0; i < phoneList.size(); i++) {
            Phone p = phoneList.get(i);
            if (p.getModel().toLowerCase().contains(part)) {
                found.add(p);
            }
        }
        printSearchResult(found);
    }

    private static void printSearchResult(ArrayList<Phone> found) {
        if (found.isEmpty()) {
            System.out.println("Жоден об'єкт не відповідає умовам пошуку.");
            return;
        }
        System.out.println("Знайдено об'єктів: " + found.size());
        for (int i = 0; i < found.size(); i++) {
            System.out.println((i + 1) + ". " + found.get(i));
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

        phoneList.add(new Phone(brand, model, price, year, storage));
        System.out.println("Phone додано. У списку: " + phoneList.size());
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

        phoneList.add(new SmartPhone(brand, model, price, year, storage, os, screenSize));
        System.out.println("SmartPhone додано. У списку: " + phoneList.size());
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

        phoneList.add(new KeypadPhone(brand, model, price, year, storage, buttons, screenType));
        System.out.println("KeypadPhone додано. У списку: " + phoneList.size());
    }

    private static void showAllPhones() {
        if (phoneList.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }
        System.out.println("\n=== УСІ ТЕЛЕФОНИ (всього: " + phoneList.size() + ") ===");
        for (int i = 0; i < phoneList.size(); i++) {
            System.out.println((i + 1) + ". " + phoneList.get(i));
        }
    }
}