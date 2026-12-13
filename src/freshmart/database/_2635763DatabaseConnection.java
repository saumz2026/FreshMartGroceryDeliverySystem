
package freshmart.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class _2635763DatabaseConnection {

    private static final String URL = "jdbc:sqlite:freshmart.db";

    public static Connection getConnection() {

        try {
            Class.forName("org.sqlite.JDBC");

            Connection connection =
                    DriverManager.getConnection(URL);

            System.out.println("FreshMart database connected successfully!");

            return connection;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());

            return null;
        }
    }
}
