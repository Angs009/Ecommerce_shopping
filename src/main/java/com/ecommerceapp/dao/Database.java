package com.ecommerceapp.dao;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    private static String databaseUrl;

    private Database() {
    }

    public static synchronized void initialize(String appPath) {
        try {
            Class.forName("org.sqlite.JDBC");
            File dataDir = new File(appPath, "data");
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }
            databaseUrl = "jdbc:sqlite:" + new File(dataDir, "ecommerce.db").getAbsolutePath();
            createTables();
            seedData();
        } catch (Exception e) {
            throw new IllegalStateException("Could not initialize database", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (databaseUrl == null) {
            throw new IllegalStateException("Database has not been initialized");
        }
        return DriverManager.getConnection(databaseUrl);
    }

    private static void createTables() throws SQLException {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "email TEXT NOT NULL UNIQUE," +
                    "password TEXT NOT NULL," +
                    "role TEXT NOT NULL)");
            st.execute("CREATE TABLE IF NOT EXISTS products (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "category TEXT NOT NULL," +
                    "description TEXT NOT NULL," +
                    "price REAL NOT NULL," +
                    "stock INTEGER NOT NULL," +
                    "image_url TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS orders (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "user_id INTEGER NOT NULL," +
                    "total REAL NOT NULL," +
                    "status TEXT NOT NULL," +
                    "created_at TEXT DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY(user_id) REFERENCES users(id))");
            st.execute("CREATE TABLE IF NOT EXISTS order_items (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "order_id INTEGER NOT NULL," +
                    "product_id INTEGER NOT NULL," +
                    "quantity INTEGER NOT NULL," +
                    "price REAL NOT NULL," +
                    "FOREIGN KEY(order_id) REFERENCES orders(id)," +
                    "FOREIGN KEY(product_id) REFERENCES products(id))");
        }
    }

    private static void seedData() throws SQLException {
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            st.execute("INSERT OR IGNORE INTO users(id, name, email, password, role) VALUES " +
                    "(1, 'Administrator', 'admin@shop.com', 'admin123', 'ADMIN')");
            st.execute("INSERT OR IGNORE INTO products(id, name, category, description, price, stock, image_url) VALUES " +
                    "(1, 'Wireless Headphones', 'Audio', 'Bluetooth headphones with active noise cancellation.', 2499, 20, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=700&q=80')," +
                    "(2, 'Smart Watch', 'Wearables', 'Fitness tracking smartwatch with heart-rate monitor.', 3999, 15, 'https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=700&q=80')," +
                    "(3, 'Laptop Pro 14', 'Computers', 'Portable performance laptop for work and entertainment.', 69999, 8, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?auto=format&fit=crop&w=700&q=80')," +
                    "(4, '4K Action Camera', 'Cameras', 'Compact action camera with waterproof body.', 11999, 12, 'https://images.unsplash.com/photo-1516035069371-29a1b244cc32?auto=format&fit=crop&w=700&q=80')");
        }
    }
}
