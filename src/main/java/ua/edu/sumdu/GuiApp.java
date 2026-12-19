package ua.edu.sumdu;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.UUID;

public class GuiApp extends Application {

    private Store store = new Store("ТехноСвіт", "м. Суми");
    private TextArea collectionArea;
    private TextArea foundArea;

    @Override
    public void start(Stage stage) {
        TextField brandField = new TextField();
        brandField.setPromptText("Бренд");

        TextField modelField = new TextField();
        modelField.setPromptText("Модель");

        TextField priceField = new TextField();
        priceField.setPromptText("Ціна");

        Button addBtn = new Button("Додати");

        // --- Вивід колекції ---
        collectionArea = new TextArea();
        collectionArea.setEditable(false);
        collectionArea.setPrefHeight(200);

        // --- Пошук за UUID ---
        TextField uuidField = new TextField();
        uuidField.setPromptText("UUID для пошуку");

        Button findBtn = new Button("Знайти");

        foundArea = new TextArea();
        foundArea.setEditable(false);
        foundArea.setPrefHeight(100);

        addBtn.setOnAction(e -> onAdd(brandField, modelField, priceField));
        findBtn.setOnAction(e -> onFind(uuidField));

        VBox root = new VBox(8,
                new Label("Додати телефон"),
                brandField,
                modelField,
                priceField,
                addBtn,
                new Label("Колекція"),
                collectionArea,
                new Label("Пошук за UUID"),
                uuidField,
                findBtn,
                foundArea
        );
        root.setPadding(new Insets(12));

        Scene scene = new Scene(root, 520, 640);
        stage.setTitle("ТехноСвіт — JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void onAdd(TextField brandField, TextField modelField, TextField priceField) {
        String brand = brandField.getText().trim();
        String model = modelField.getText().trim();

        if (brand.isEmpty() || model.isEmpty()) {
            collectionArea.setText("Бренд і модель не можуть бути порожніми.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceField.getText().trim());
        } catch (NumberFormatException ex) {
            collectionArea.setText("Ціна має бути числом.");
            return;
        }

        if (price < 0) {
            collectionArea.setText("Ціна не може бути від'ємною.");
            return;
        }

        Phone p = new ClassicPhone(brand, model, price, 2024, 64);
        store.addNewPhone(p, 1);

        brandField.clear();
        modelField.clear();
        priceField.clear();
        refreshCollection();
    }

    private void onFind(TextField uuidField) {
        String input = uuidField.getText().trim();
        if (input.isEmpty()) {
            foundArea.setText("Введіть UUID.");
            return;
        }

        UUID uuid;
        try {
            uuid = UUID.fromString(input);
        } catch (IllegalArgumentException ex) {
            foundArea.setText("Некоректний формат UUID.");
            return;
        }

        Phone found = null;
        for (int i = 0; i < store.getPhones().size(); i++) {
            Phone p = store.getPhones().get(i);
            if (p.getUuid().equals(uuid)) {
                found = p;
                break;
            }
        }

        if (found == null) {
            foundArea.setText("Об'єкт не знайдено.");
        } else {
            foundArea.setText("Знайдено:\n" + found.toString());
        }
    }

    private void refreshCollection() {
        StringBuilder sb = new StringBuilder();
        if (store.getPhones().isEmpty()) {
            sb.append("Колекція порожня.");
        } else {
            for (int i = 0; i < store.getPhones().size(); i++) {
                Phone p = store.getPhones().get(i);
                sb.append(p.getBrand())
                        .append(" ")
                        .append(p.getModel())
                        .append(" | UUID: ")
                        .append(p.getUuid())
                        .append("\n");
            }
        }
        collectionArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        launch(args);
    }
}