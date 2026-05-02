package com.ecommerceapp.servlet;

import com.ecommerceapp.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/admin/customers")
public class AdminCustomerServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!AdminProductServlet.isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.setAttribute("customers", userDAO.findCustomers());
        req.getRequestDispatcher("/WEB-INF/views/admin-customers.jsp").forward(req, resp);
    }
}
