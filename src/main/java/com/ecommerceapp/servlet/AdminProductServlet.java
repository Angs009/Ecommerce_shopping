package com.ecommerceapp.servlet;

import com.ecommerceapp.dao.ProductDAO;
import com.ecommerceapp.model.Product;
import com.ecommerceapp.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/products")
public class AdminProductServlet extends HttpServlet {
    private final ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("products", productDAO.findAll());
        req.getRequestDispatcher("/WEB-INF/views/admin-products.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        String action = req.getParameter("action");
        if ("delete".equals(action)) {
            productDAO.delete(Integer.parseInt(req.getParameter("productId")));
        } else {
            Product product = new Product();
            product.setName(req.getParameter("name"));
            product.setCategory(req.getParameter("category"));
            product.setDescription(req.getParameter("description"));
            product.setPrice(Double.parseDouble(req.getParameter("price")));
            product.setStock(Integer.parseInt(req.getParameter("stock")));
            product.setImageUrl(req.getParameter("imageUrl"));
            productDAO.save(product);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/products");
    }

    static boolean isAdmin(HttpServletRequest req) {
        User user = (User) req.getSession().getAttribute("user");
        return user != null && user.isAdmin();
    }
}
