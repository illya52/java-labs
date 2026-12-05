package ua.edu.sumdu;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Phone> phoneList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        FileManager.loadPhones(phoneList);
        while (running) {
            System.out.println("\n=== ГОЛОВНЕ МЕНЮ ===");
            System.out.println("1. Створити новий об'єкт");
            System.out.println("2. Вивести інформацію про всі об'єкти");
            System.out.println("0. Завершити роботу");
            System.out.print("Ваш вибір: ");

            String choiceStr = scanner.nextLine().trim();

            switch (choiceStr) {
                case "1":
                    createObjectMenu();
                    break;
                case "2":
                    showAllPhones();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
        FileManager.savePhones(phoneList);
        System.out.println("Програма завершена.");
    }

    private static void createObjectMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Виберіть тип об'єкта ---");
            System.out.println("1. Звичайний Phone");
            System.out.println("2. SmartPhone");
            System.out.println("3. KeypadPhone");
            System.out.println("4. GamingPhone (ігровий)");
            System.out.println("5. RuggedPhone (захищений)");
            System.out.println("0. Повернутися в головне меню");
            System.out.print("Ваш вибір: ");

            String typeChoice = scanner.nextLine().trim();

            switch (typeChoice) {
                case "1": addPhone(); back = true; break;
                case "2": addSmartPhone(); back = true; break;
                case "3": addKeypadPhone(); back = true; break;
                case "4": addGamingPhone(); back = true; break;
                case "5": addRuggedPhone(); back = true; break;
                case "0": back = true; break;
                default: System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }


    private static void addPhone() {
        try {
            System.out.print("Бренд: "); String brand = scanner.nextLine().trim();
            System.out.print("Модель: "); String model = scanner.nextLine().trim();
            System.out.print("Ціна: "); double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Рік випуску: "); int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Пам'ять (ГБ): "); int storage = Integer.parseInt(scanner.nextLine().trim());

            phoneList.add(new Phone(brand, model, price, year, storage));
            System.out.println("Phone успішно додано!");
        } catch (Exception e) {
            System.out.println("Помилка введення! Спробуйте ще раз.");
        }
    }

    private static void addSmartPhone() {
        try {
            System.out.print("Бренд: "); String brand = scanner.nextLine().trim();
            System.out.print("Модель: "); String model = scanner.nextLine().trim();
            System.out.print("Ціна: "); double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Рік випуску: "); int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Пам'ять (ГБ): "); int storage = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Операційна система: "); String os = scanner.nextLine().trim();
            System.out.print("Діагональ екрану: "); double screenSize = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

            phoneList.add(new SmartPhone(brand, model, price, year, storage, os, screenSize));
            System.out.println("SmartPhone успішно додано!");
        } catch (Exception e) {
            System.out.println("Помилка введення! Спробуйте ще раз.");
        }
    }

    private static void addKeypadPhone() {
        try {
            System.out.print("Бренд: "); String brand = scanner.nextLine().trim();
            System.out.print("Модель: "); String model = scanner.nextLine().trim();
            System.out.print("Ціна: "); double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Рік випуску: "); int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Пам'ять (ГБ): "); int storage = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Є фізичні кнопки? (true/false): "); boolean hasButtons = Boolean.parseBoolean(scanner.nextLine().trim());
            System.out.print("Тип екрану: "); String screenType = scanner.nextLine().trim();

            phoneList.add(new KeypadPhone(brand, model, price, year, storage, hasButtons, screenType));
            System.out.println("KeypadPhone успішно додано!");
        } catch (Exception e) {
            System.out.println("Помилка введення! Спробуйте ще раз.");
        }
    }

    private static void addGamingPhone() {
        try {
            System.out.print("Бренд: "); String brand = scanner.nextLine().trim();
            System.out.print("Модель: "); String model = scanner.nextLine().trim();
            System.out.print("Ціна: "); double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Рік випуску: "); int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Пам'ять (ГБ): "); int storage = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Операційна система: "); String os = scanner.nextLine().trim();
            System.out.print("Діагональ екрану: "); double screenSize = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Є тригери? (true/false): "); boolean hasTriggers = Boolean.parseBoolean(scanner.nextLine().trim());

            phoneList.add(new GamingPhone(brand, model, price, year, storage, os, screenSize, hasTriggers));
            System.out.println("GamingPhone успішно додано!");
        } catch (Exception e) {
            System.out.println("Помилка введення! Спробуйте ще раз.");
        }
    }

    private static void addRuggedPhone() {
        try {
            System.out.print("Бренд: "); String brand = scanner.nextLine().trim();
            System.out.print("Модель: "); String model = scanner.nextLine().trim();
            System.out.print("Ціна: "); double price = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            System.out.print("Рік випуску: "); int year = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Пам'ять (ГБ): "); int storage = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Є фізичні кнопки? (true/false): "); boolean hasButtons = Boolean.parseBoolean(scanner.nextLine().trim());
            System.out.print("Тип екрану: "); String screenType = scanner.nextLine().trim();
            System.out.print("Стандарт захисту (напр. IP68): "); String ipRating = scanner.nextLine().trim();
            System.out.print("Удароміцність (метри): "); double dropResistance = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));

            phoneList.add(new RuggedPhone(brand, model, price, year, storage, hasButtons, screenType, ipRating, dropResistance));
            System.out.println("RuggedPhone успішно додано!");
        } catch (Exception e) {
            System.out.println("Помилка введення! Спробуйте ще раз.");
        }
    }

    private static void showAllPhones() {
        if (phoneList.isEmpty()) {
            System.out.println("Список порожній.");
            return;
        }

        System.out.println("\n=== СПИСОК УСІХ ОБ'ЄКТІВ (Всього: " + phoneList.size() + ") ===");
        for (Phone p : phoneList) {
            System.out.println("➤ " + p);

            if (p instanceof GamingPhone) {
                System.out.println("   [Це ігровий смартфон]");
            } else if (p instanceof RuggedPhone) {
                System.out.println("   [Це захищений кнопковий телефон]");
            } else if (p instanceof SmartPhone) {
                System.out.println("   [Це смартфон]");
            } else if (p instanceof KeypadPhone) {
                System.out.println("   [Це кнопковий телефон]");
            } else {
                System.out.println("   [Це звичайний телефон]");
            }
        }
    }

}