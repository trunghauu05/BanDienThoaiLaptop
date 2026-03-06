package Controllers;

import DALs.ProductDAO;
import Models.Product;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
// ĐÃ BỎ import java.io.IOException;
// ĐÃ BỎ import jakarta.servlet.http.Cookie;
import java.io.IOException;
import java.util.List;

public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ĐÃ BỎ: Toàn bộ logic lấy username từ cookie (AdminFilter đã lo việc phân quyền)
        // Điều hướng Action
        String action = request.getParameter("action") != null ? request.getParameter("action") : "";
        switch (action) {
            case "add":
                doGetAdd(request, response);
                break;
            case "update":
                doGetUpdate(request, response);
                break;
            case "delete":
                doGetDelete(request, response);
                break;
            default:
                doGetRead(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action") != null ? request.getParameter("action") : "";
        switch (action) {
            case "add":
                doPostAdd(request, response);
                break;
            case "update":
                doPostUpdate(request, response);
                break;
            case "delete":
                doPostDelete(request, response);
                break;
        }
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetAdd(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 1. Gọi DAO để lấy toàn bộ danh sách Category từ Database
        DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
        List<Models.Category> categories = categoryDAO.getAllCategories();

        // 2. Đóng gói danh sách này vào request để gửi sang trang JSP
        request.setAttribute("categories", categories);

        // 3. Chuyển hướng sang trang addProduct.jsp
        request.getRequestDispatcher("/views/admin/product-management/addProduct.jsp").forward(request, response);
    }

    private void doPostAdd(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            double price = Double.parseDouble(request.getParameter("price"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            String img = request.getParameter("img");

            // --- SỬA ĐOẠN NÀY ---
            // Lấy ID từ thẻ select bên JSP
            int categoryID = Integer.parseInt(request.getParameter("categoryId"));
            // --------------------

            Models.Product p = new Models.Product();
            p.setName(name);
            p.setDescription(description);
            p.setPrice(price);
            p.setQuantity(quantity);
            p.setImage(img);
            p.setCategoryID(categoryID); // Gán đúng ID đã chọn

            DALs.ProductDAO products = new DALs.ProductDAO();
            boolean rs = products.insertProduct(p);

            if (rs) {
                response.sendRedirect(request.getContextPath() + "/admin/product");
            } else {
                // Nếu lỗi, cần load lại danh sách category để hiện lại form
                DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
                request.setAttribute("categories", categoryDAO.getAllCategories());

                request.setAttribute("error", "Add products Error! Check if Category exists.");
                request.getRequestDispatcher("/views/admin/product-management/addProduct.jsp").forward(request, response);
            }
        } catch (Exception e) {
            // Nếu lỗi catch, cũng cần load lại danh sách category
            DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
            request.setAttribute("categories", categoryDAO.getAllCategories());

            request.setAttribute("error", "Invalid data! " + e.getMessage());
            request.getRequestDispatcher("/views/admin/product-management/addProduct.jsp").forward(request, response);
        }
    }

    private void doGetUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int idProduct = Integer.parseInt(request.getParameter("id"));
            ProductDAO productDAO = new ProductDAO();
            Product product = productDAO.getProductByID(idProduct);

            // --- THÊM ĐOẠN NÀY ---
            DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
            List<Models.Category> categories = categoryDAO.getAllCategories();
            request.setAttribute("categories", categories);
            // --------------------

            request.setAttribute("product", product);
            request.getRequestDispatcher("/views/admin/product-management/updateProduct.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/product");
        }
    }

    private void doPostUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            double price = Double.parseDouble(request.getParameter("price"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));
            String img = request.getParameter("img");

            // --- SỬA ĐOẠN NÀY (Bỏ dòng int categoryID = 1 cũ đi) ---
            int categoryID = Integer.parseInt(request.getParameter("categoryId"));
            // -------------------------------------------------------

            Product p = new Product();
            p.setProductID(id);
            p.setName(name);
            p.setDescription(description);
            p.setPrice(price);
            p.setQuantity(quantity);
            p.setImage(img);
            p.setCategoryID(categoryID); // Đã có ID chuẩn

            ProductDAO products = new ProductDAO();
            boolean rs = products.updateProduct(p);

            if (rs) {
                response.sendRedirect(request.getContextPath() + "/admin/product");
            } else {
                // Nếu lỗi, phải load lại list categories để hiện lại form
                DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
                request.setAttribute("categories", categoryDAO.getAllCategories());

                request.setAttribute("error", "Update products error!");
                request.getRequestDispatcher("/views/admin/product-management/updateProduct.jsp").forward(request, response);
            }
        } catch (Exception e) {
            // Tương tự, nếu lỗi cũng phải load lại
            DALs.CategoryDAO categoryDAO = new DALs.CategoryDAO();
            request.setAttribute("categories", categoryDAO.getAllCategories());

            request.setAttribute("error", "Invalid input! " + e.getMessage());
            request.getRequestDispatcher("/views/admin/product-management/updateProduct.jsp").forward(request, response);
        }
    }

    private void doGetDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // Logic Delete nên chuyển sang POST. Tuy nhiên, nếu bạn muốn dùng GET để lấy thông tin xác nhận:
        try {
            int idProduct = Integer.parseInt(request.getParameter("id"));
            ProductDAO productDAO = new ProductDAO();
            Product product = productDAO.getProductByID(idProduct);

            request.setAttribute("product", product);
            request.getRequestDispatcher("/views/admin/product-management/deleteProduct.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/admin/product");
        }
    }

    private void doPostDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id")); // ID là int
            ProductDAO products = new ProductDAO();
            boolean rs = products.deleteProduct(id); // Gọi hàm deleteProduct(int id)

            if (rs) {
                response.sendRedirect(request.getContextPath() + "/admin/product");
            } else {
                request.setAttribute("error", "Delete products error!");
                response.sendRedirect(request.getContextPath() + "/admin/product?error=deletefail");
            }
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/admin/product?error=data");
        }
    }

    private void doGetRead(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        ProductDAO productDAO = new ProductDAO();
        List<Product> products = productDAO.getAllProducts(); // Gọi hàm getAllProducts()

        request.setAttribute("products", products);
        request.getRequestDispatcher("/views/admin/product-management/listProduct.jsp").forward(request, response);
    }
}
