package ua.edu.sumdu;

import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FILE_NAME = "input.txt";

    public static void savePhones(ArrayList<Phone> phones) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Phone p : phones) {
                if (p instanceof GamingPhone) {
                    GamingPhone gp = (GamingPhone) p;
                    writer.write("GamingPhone;" + gp.getBrand() + ";" + gp.getModel() + ";" +
                            gp.getPrice() + ";" + gp.getYear() + ";" + gp.getStorage() + ";" +
                            gp.getOs() + ";" + gp.getScreenSize() + ";" +
                            gp.isHasTriggers());

                } else if (p instanceof RuggedPhone) {
                    RuggedPhone rp = (RuggedPhone) p;
                    writer.write("RuggedPhone;" + rp.getBrand() + ";" + rp.getModel() + ";" +
                            rp.getPrice() + ";" + rp.getYear() + ";" + rp.getStorage() + ";" +
                            rp.isHasPhysicalButtons() + ";" + rp.getScreenType() + ";" +
                            rp.getIpRating() + ";" + rp.getDropResistance());
                } else if (p instanceof SmartPhone) {
                    SmartPhone sp = (SmartPhone) p;
                    writer.write("SmartPhone;" + sp.getBrand() + ";" + sp.getModel() + ";" +
                            sp.getPrice() + ";" + sp.getYear() + ";" + sp.getStorage() + ";" +
                            sp.getOs() + ";" + sp.getScreenSize());
                } else if (p instanceof KeypadPhone) {
                    KeypadPhone kp = (KeypadPhone) p;
                    writer.write("KeypadPhone;" + kp.getBrand() + ";" + kp.getModel() + ";" +
                            kp.getPrice() + ";" + kp.getYear() + ";" + kp.getStorage() + ";" +
                            kp.isHasPhysicalButtons() + ";" + kp.getScreenType());
                } else {
                    writer.write("Phone;" + p.getBrand() + ";" + p.getModel() + ";" +
                            p.getPrice() + ";" + p.getYear() + ";" + p.getStorage());
                }
                writer.newLine();
            }
            System.out.println("Дані успішно збережено у файл " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Помилка збереження у файл: " + e.getMessage());
        }
    }

    public static void loadPhones(ArrayList<Phone> phones) {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("Файл " + FILE_NAME + " не знайдено. Починаємо з порожнього списку.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length < 6) continue; // Пропускаємо некоректні рядки

                try {
                    String type = parts[0];
                    String brand = parts[1];
                    String model = parts[2];
                    double price = Double.parseDouble(parts[3]);
                    int year = Integer.parseInt(parts[4]);
                    int storage = Integer.parseInt(parts[5]);

                    if (type.equals("GamingPhone") && parts.length == 9) { // Тепер 9 частин, бо прибрали вентилятори
                        phones.add(new GamingPhone(brand, model, price, year, storage,
                                parts[6], Double.parseDouble(parts[7]),
                                Boolean.parseBoolean(parts[8]))); // Передаємо тільки тригери
                    } else if (type.equals("RuggedPhone") && parts.length == 10) {
                        phones.add(new RuggedPhone(brand, model, price, year, storage,
                                Boolean.parseBoolean(parts[6]), parts[7],
                                parts[8], Double.parseDouble(parts[9])));
                    } else if (type.equals("SmartPhone") && parts.length == 8) {
                        phones.add(new SmartPhone(brand, model, price, year, storage,
                                parts[6], Double.parseDouble(parts[7])));
                    } else if (type.equals("KeypadPhone") && parts.length == 8) {
                        phones.add(new KeypadPhone(brand, model, price, year, storage,
                                Boolean.parseBoolean(parts[6]), parts[7]));
                    } else if (type.equals("Phone") && parts.length == 6) {
                        phones.add(new Phone(brand, model, price, year, storage));
                    } else {
                        System.out.println("⚠️ Пропущено некоректний рядок: " + line);
                        continue;
                    }
                    count++;
                } catch (Exception e) {
                    System.out.println("⚠️ Помилка в рядку: " + line + " (" + e.getMessage() + ")");
                }
            }
            System.out.println("Завантажено об'єктів з файлу: " + count);
        } catch (IOException e) {
            System.out.println("Помилка читання файлу: " + e.getMessage());
        }
    }
}