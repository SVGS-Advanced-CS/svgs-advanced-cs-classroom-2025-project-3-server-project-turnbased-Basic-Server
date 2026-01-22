package com.svgs.gameLogic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.concurrent.ThreadLocalRandom;

import com.svgs.model.Category;

public class Helper {
    private static final String charSet = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static Connection conn = createConnection();

    

    static String generateUid(int n) {
        String result = "";
        for (int i = 0; i < n; i++) {
            result += charSet.charAt((int) (ThreadLocalRandom.current().nextDouble() * charSet.length()));
        }
        return result;
    }

    static Game generateGame() {
        HashMap<Integer, String> cats = new HashMap<>();
        new Game("idk", new Category[0]);
    }

    static String generateName() {
        String query = "SELECT * FROM names ORDER BY RANDOM() LIMIT 1";
        try (Statement state = conn.createStatement()) {
            ResultSet rs = state.executeQuery(query);
            if (rs.next()) {
                String name = rs.getString("name");
                return name;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Anthony Tyler";
    }

    static Connection createConnection() {
        String url = "jdbc:sqlite:./src/main/resources/names.db";
        try {
            conn = DriverManager.getConnection(url);
            return conn;
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }
}
