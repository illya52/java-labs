package ua.edu.sumdu;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseManager {

    private String url;
    private String user;
    private String password;

    public DatabaseManager(String configPath) {
        loadConfig(configPath);
    }

    private void loadConfig(String configPath) {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(configPath)) {
            props.load(fis);
            this.url = props.getProperty("db.url");
            this.user = props.getProperty("db.user");
            this.password = props.getProperty("db.password");
            System.out.println("Конфігурацію БД завантажено з " + configPath);
        } catch (IOException e) {
            System.out.println("Помилка SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Connection getConnection() throws SQLException {
        System.out.println("Спроба підключення до: " + url);
        System.out.println("Користувач: " + user);
        return DriverManager.getConnection(url, user, password);
    }

    public void insertPhone(Phone ph, int quantity) {
        String sql = "INSERT INTO phones (type, brand, model, price, year, storage, os, screen_size, has_buttons, screen_type) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, getTypeName(ph));
            ps.setString(2, ph.getBrand());
            ps.setString(3, ph.getModel());
            ps.setDouble(4, ph.getPrice());
            ps.setInt(5, ph.getYear());
            ps.setInt(6, ph.getStorage());

            if (ph instanceof SmartPhone) {
                SmartPhone sp = (SmartPhone) ph;
                ps.setString(7, sp.getOs());
                ps.setDouble(8, sp.getScreenSize());
                ps.setNull(9, java.sql.Types.BOOLEAN);
                ps.setNull(10, java.sql.Types.VARCHAR);
            } else if (ph instanceof KeypadPhone) {
                KeypadPhone kp = (KeypadPhone) ph;
                ps.setNull(7, java.sql.Types.VARCHAR);
                ps.setNull(8, java.sql.Types.DOUBLE);
                ps.setBoolean(9, kp.isHasPhysicalButtons());
                ps.setString(10, kp.getScreenType());
            } else {
                ps.setNull(7, java.sql.Types.VARCHAR);
                ps.setNull(8, java.sql.Types.DOUBLE);
                ps.setNull(9, java.sql.Types.BOOLEAN);
                ps.setNull(10, java.sql.Types.VARCHAR);
            }

            int rows = ps.executeUpdate();
            System.out.println("INSERT виконано, рядків: " + rows + " (type=" + getTypeName(ph) + ")");

        } catch (SQLException e) {
            System.out.println("Помилка SQL: " + e.getMessage());
        }
    }

    private String getTypeName(Phone ph) {
        if (ph instanceof SmartPhone) {
            return "SMARTPHONE";
        } else if (ph instanceof KeypadPhone) {
            return "KEYPADPHONE";
        } else {
            return "PHONE";
        }
    }
}