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

        System.out.println("waiting as "+ username +" for "+ url +" driver "+ driver);
        Class.forName(driver);
        int n = 3;
        int sleep = 10000;
        int count = 1;
        do {
            try {
                System.out.println("attemtp "+ count +" of "+ n);
                try (Connection con = DriverManager.getConnection(url, username, password)) {
                    System.out.println("success");
                    System.exit(0);
                }
            } catch (SQLException e) {
                count++;
                if (count <= n) {
                    Thread.sleep(sleep);
                }
            }
        } while (count <= n);
        System.exit(1);
    }
}
