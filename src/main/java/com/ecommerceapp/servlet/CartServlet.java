package com.ecommerceapp.servlet;

import com.ecommerceapp.dao.ProductDAO;
import com.ecommerceapp.model.CartItem;
import com.ecommerceapp.model.Product;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        prepareCart(req);
        req.getRequestDispatcher("/WEB-INF/views/cart.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");
        int productId = parseInt(req.getParameter("productId"));
        List<CartItem> cart = getCart(req);

        if ("add".equals(action)) {
            addToCart(cart, productId);
        } else if ("remove".equals(action)) {
            removeFromCart(cart, productId);
        } else if ("clear".equals(action)) {
            cart.clear();
        }

        resp.sendRedirect(req.getContextPath() + "/cart");
    }

    private void addToCart(List<CartItem> cart, int productId) {
        for (CartItem item : cart) {
            if (item.getProduct().getId() == productId) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }
        Product product = productDAO.findById(productId);
        if (product != null) {
            cart.add(new CartItem(product, 1));
        }
    }

    private void removeFromCart(List<CartItem> cart, int productId) {
        Iterator<CartItem> it = cart.iterator();
        while (it.hasNext()) {
            if (it.next().getProduct().getId() == productId) {
                it.remove();
                return;
            }
        }
    }

    static List<CartItem> getCart(HttpServletRequest req) {
        List<CartItem> cart = (List<CartItem>) req.getSession().getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            req.getSession().setAttribute("cart", cart);
        }
        return cart;
    }

    static double prepareCart(HttpServletRequest req) {
        List<CartItem> cart = getCart(req);
        double total = 0;
        for (CartItem item : cart) {
            total += item.getSubtotal();
        }
        req.setAttribute("cart", cart);
        req.setAttribute("cartTotal", total);
        return total;
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (Exception e) {
            return 0;
        }
    }
}
