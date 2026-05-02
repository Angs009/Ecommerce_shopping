package com.ecommerceapp.dao;

import com.ecommerceapp.model.CartItem;
import com.ecommerceapp.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class OrderDAO {
    public int createOrder(User user, List<CartItem> cart, double total) {
        String orderSql = "INSERT INTO orders(user_id, total, status) VALUES (?, ?, 'PLACED')";
        String itemSql = "INSERT INTO order_items(order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
        try (Connection con = Database.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement orderPs = con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS)) {
                orderPs.setInt(1, user.getId());
                orderPs.setDouble(2, total);
                orderPs.executeUpdate();
                int orderId;
                try (ResultSet keys = orderPs.getGeneratedKeys()) {
                    keys.next();
                    orderId = keys.getInt(1);
                }
                try (PreparedStatement itemPs = con.prepareStatement(itemSql)) {
                    for (CartItem item : cart) {
                        itemPs.setInt(1, orderId);
                        itemPs.setInt(2, item.getProduct().getId());
                        itemPs.setInt(3, item.getQuantity());
                        itemPs.setDouble(4, item.getProduct().getPrice());
                        itemPs.addBatch();
                    }
                    itemPs.executeBatch();
                }
                con.commit();
                return orderId;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not create order", e);
        }
    }
}
