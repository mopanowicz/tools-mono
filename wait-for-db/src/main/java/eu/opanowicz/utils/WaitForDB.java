package eu.opanowicz.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class WaitForDB {
    public static void main(String[] args) throws ClassNotFoundException, InterruptedException {
        String username = System.getenv("datasource_username");
        String password = System.getenv("datasource_password");
        String url = System.getenv("datasource_url");
        String driver = System.getenv("datasource_driver_class_name");
        Class.forName(driver);
        int n = 3;
        int sleep = 60000;
        int count = 0;
        do {
            try {
                try (Connection con = DriverManager.getConnection(url, username, password)) {
                    System.exit(0);
                }
            } catch (SQLException e) {
                count++;
                if (count < n) {
                    Thread.sleep(sleep);
                }
            }
        } while (count < n);
        System.exit(1);
    }
}
