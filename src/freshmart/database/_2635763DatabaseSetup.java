
package freshmart.database;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class _2635763DatabaseSetup {

    public static void createTables() {

        String customers = """
            CREATE TABLE IF NOT EXISTS customers (
                customer_id INTEGER PRIMARY KEY AUTOINCREMENT,
                nic TEXT UNIQUE NOT NULL,
                full_name TEXT NOT NULL,
                contact_number TEXT NOT NULL,
                delivery_address TEXT NOT NULL,
                email TEXT UNIQUE NOT NULL
            )
            """;

        String products = """
            CREATE TABLE IF NOT EXISTS products (
                product_id INTEGER PRIMARY KEY AUTOINCREMENT,
                product_name TEXT NOT NULL,
                category TEXT NOT NULL,
                unit_price REAL NOT NULL,
                stock_quantity INTEGER NOT NULL,
                status TEXT NOT NULL
            )
            """;

        String orders = """
            CREATE TABLE IF NOT EXISTS orders (
                order_id INTEGER PRIMARY KEY AUTOINCREMENT,
                customer_id INTEGER NOT NULL,
                delivery_date TEXT NOT NULL,
                time_slot TEXT NOT NULL,
                order_status TEXT NOT NULL,
                product_total REAL NOT NULL,
                discount REAL NOT NULL,
                delivery_fee REAL NOT NULL,
                tax REAL NOT NULL,
                final_amount REAL NOT NULL,
                FOREIGN KEY (customer_id)
                    REFERENCES customers(customer_id)
            )
            """;

        String orderItems = """
            CREATE TABLE IF NOT EXISTS order_items (
                item_id INTEGER PRIMARY KEY AUTOINCREMENT,
                order_id INTEGER NOT NULL,
                product_id INTEGER NOT NULL,
                quantity INTEGER NOT NULL,
                unit_price REAL NOT NULL,
                FOREIGN KEY (order_id)
                    REFERENCES orders(order_id),
                FOREIGN KEY (product_id)
                    REFERENCES products(product_id)
            )
            """;

        String invoices = """
            CREATE TABLE IF NOT EXISTS invoices (
                invoice_id INTEGER PRIMARY KEY AUTOINCREMENT,
                order_id INTEGER NOT NULL,
                invoice_date TEXT NOT NULL,
                final_amount REAL NOT NULL,
                FOREIGN KEY (order_id)
                    REFERENCES orders(order_id)
            )
            """;

        try (Connection connection =
                     _2635763DatabaseConnection.getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(customers);
            statement.execute(products);
            statement.execute(orders);
            statement.execute(orderItems);
            statement.execute(invoices);

            System.out.println("All FreshMart tables created successfully!");

        } catch (SQLException e) {
            System.out.println("Database table creation failed!");
            e.printStackTrace();
        }
    }
}
