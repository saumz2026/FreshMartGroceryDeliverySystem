
package freshmart.database;

import java.sql.Connection;

public class _2635763DatabaseTest {

    public static void main(String[] args) {

        Connection connection =
                _2635763DatabaseConnection.getConnection();

        if (connection != null) {
            System.out.println("FreshMart database is ready!");

            try {
                connection.close();
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
