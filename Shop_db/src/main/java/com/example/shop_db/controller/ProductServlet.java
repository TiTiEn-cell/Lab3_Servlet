package com.example.shop_db.controller;



import com.example.shop_db.dao.ProductDAO;
import com.example.shop_db.model.Product;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/")
public class ProductServlet extends HttpServlet {

    private ProductDAO productDAO;

    public void init() {
        productDAO = new ProductDAO();
    }

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getServletPath();

        try {

            switch (action) {

                case "/new":
                    showNewForm(request, response);
                    break;

                case "/insert":
                    insertProduct(request, response);
                    break;

                case "/delete":
                    deleteProduct(request, response);
                    break;

                case "/edit":
                    showEditForm(request, response);
                    break;

                case "/update":
                    updateProduct(request, response);
                    break;

                default:
                    listProducts(request, response);
                    break;
            }

        } catch (Exception ex) {
            throw new ServletException(ex);
        }
    }

    private void listProducts(HttpServletRequest request,
                              HttpServletResponse response)
            throws ServletException, IOException {

        List<Product> listProducts =
                productDAO.selectAllProducts();

        request.setAttribute("listProducts", listProducts);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("product-list.jsp");

        dispatcher.forward(request, response);
    }

    private void showNewForm(HttpServletRequest request,
                             HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("product-form.jsp");

        dispatcher.forward(request, response);
    }

    private void showEditForm(HttpServletRequest request,
                              HttpServletResponse response)
            throws Exception {

        int id = Integer.parseInt(request.getParameter("id"));

        Product existingProduct =
                productDAO.selectProduct(id);

        request.setAttribute("product", existingProduct);

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("product-form.jsp");

        dispatcher.forward(request, response);
    }

    private void insertProduct(HttpServletRequest request,
                               HttpServletResponse response)
            throws IOException {

        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String urlImage = request.getParameter("urlImage");

        Product newProduct =
                new Product(name, price, urlImage);

        productDAO.insertProduct(newProduct);

        response.sendRedirect("list");
    }

    private void updateProduct(HttpServletRequest request,
                               HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");

        double price =
                Double.parseDouble(request.getParameter("price"));

        String urlImage = request.getParameter("urlImage");

        Product book =
                new Product(id, name, price, urlImage);

        productDAO.updateProduct(book);

        response.sendRedirect("list");
    }

    private void deleteProduct(HttpServletRequest request,
                               HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        productDAO.deleteProduct(id);

        response.sendRedirect("list");
    }
}
