package com.svgs.gameLogic;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashSet;

public class loadNames {
    @SuppressWarnings("CallToPrintStackTrace")
    public static void main(String[] args) {
        HashSet<String> names = new HashSet<>();
        try (BufferedReader br = new BufferedReader(new FileReader("./src/main/resources/list.txt"))) {
            br.lines().filter(s -> s.length() >= 3).forEach(names::add);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Connection conn = Helper.createConnection();
        try {
            conn.setAutoCommit(false);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        String update = "INSERT INTO names (name) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(update)) {
            for (String name : names) {
                ps.setString(1, name);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            conn.commit();
            conn.close();
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (Exception sq) {
                sq.printStackTrace();
            }
            e.printStackTrace();
        }
    }

}
