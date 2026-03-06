package Controllers;

import DALs.ProductDAO;
import Models.CartItem;
import Models.Product;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGetRead(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Logic check login vẫn phải giữ lại vì action add/update/delete cần Session
        HttpSession session = request.getSession();
        if (session.getAttribute("account") == null) {
            request.setAttribute("loginError", "Please login to add items to cart!");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        String action = request.getParameter("action");
        switch (action) {
            case "add":
                doPostAdd(request, response);
                break;
            case "delete":
                doPostDelete(request, response);
                break;
            case "update":
                doPostUpdate(request, response);
                break;
            default:
                response.sendRedirect("cart");
                break;
        }
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetRead(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        double totalMoney = cart.stream().mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity()).sum();

        request.setAttribute("totalMoney", totalMoney);
        request.getRequestDispatcher("/views/cart.jsp").forward(request, response);
    }

    private void doPostAdd(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            ProductDAO dao = new ProductDAO();
            Product p = dao.getProductByID(id);

            int quantityToAdd = 1;
            String quantityRaw = request.getParameter("quantity");
            if (quantityRaw != null && !quantityRaw.isEmpty()) {
                quantityToAdd = Integer.parseInt(quantityRaw);
            }

            boolean found = false;
            for (CartItem item : cart) {
                if (item.getProduct().getProductID() == id) {
                    item.setQuantity(item.getQuantity() + quantityToAdd);
                    found = true;
                    break;
                }
            }
            if (!found) {
                cart.add(new CartItem(p, quantityToAdd));
            }

            // Lưu lại
            saveAndRedirect(session, cart, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("home");
        }
    }

    private void doPostDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            if (cart != null) {
                cart.removeIf(item -> item.getProduct().getProductID() == id);
            }

            // Lưu lại
            saveAndRedirect(session, cart, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("cart");
        }
    }

    private void doPostUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            if (cart != null) {
                for (CartItem item : cart) {
                    if (item.getProduct().getProductID() == id) {
                        if (quantity > 0) {
                            item.setQuantity(quantity);
                        } else {
                            cart.remove(item);
                        }
                        break;
                    }
                }
            }
            // Lưu lại
            saveAndRedirect(session, cart, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("cart");
        }
    }

    // Hàm phụ trợ để tránh lặp code lưu giỏ hàng
    private void saveAndRedirect(HttpSession session, List<CartItem> cart, HttpServletResponse response) throws IOException {
        session.setAttribute("cart", cart);
        Models.User user = (Models.User) session.getAttribute("account");
        if (user != null) {
            DALs.CartDAO cartDAO = new DALs.CartDAO();
            cartDAO.saveCartToDB(user.getUserID(), cart);
        }
        response.sendRedirect("cart");
    }
}
