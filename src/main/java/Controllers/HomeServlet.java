package Controllers;

import DALs.CategoryDAO;
import DALs.ProductDAO;
import Models.Category;
import Models.Product;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action") != null ? request.getParameter("action") : "";

        switch (action) {
            case "detail":
                doGetDetail(request, response);
                break;
            default:
                doGetHome(request, response);
                break;
        }
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetDetail(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        ProductDAO productDAO = new ProductDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            Product product = productDAO.getProductByID(id);

            List<Category> categories = categoryDAO.getAllCategories();

            request.setAttribute("product", product);
            request.setAttribute("categories", categories);
            request.getRequestDispatcher("/views/productDetail.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }

    private void doGetHome(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        ProductDAO productDAO = new ProductDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        try {
            String search = request.getParameter("search");
            String cateIdRaw = request.getParameter("categoryId");
            int categoryId = 0;

            if (cateIdRaw != null && !cateIdRaw.trim().isEmpty()) {
                categoryId = Integer.parseInt(cateIdRaw);
            }

            List<Product> products = productDAO.searchProducts(search, categoryId);
            List<Category> categories = categoryDAO.getAllCategories();

            request.setAttribute("products", products);
            request.setAttribute("categories", categories);

            request.getRequestDispatcher("/views/home.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/home");
        }
    }
}
