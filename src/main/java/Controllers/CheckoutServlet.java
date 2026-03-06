package Controllers;

import DALs.CartDAO;
import DALs.OrderDAO;
import Models.CartItem;
import Models.User;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGetCheckout(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPostCheckout(request, response);
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetCheckout(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("account");

        // 1. Bắt buộc đăng nhập mới được thanh toán
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        // 2. Kiểm tra giỏ hàng có trống không
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart");
            return;
        }

        // 3. Tính tổng tiền để hiển thị
        double totalMoney = cart.stream().mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity()).sum();
        request.setAttribute("totalMoney", totalMoney);

        // 4. Chuyển sang trang điền thông tin
        request.getRequestDispatcher("/views/checkout.jsp").forward(request, response);
    }

    private void doPostCheckout(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("account");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (user != null && cart != null && !cart.isEmpty()) {

            String address = request.getParameter("address");
            String phone = request.getParameter("phone");

            OrderDAO orderDAO = new OrderDAO();
            boolean result = orderDAO.createOrder(user, cart, address, phone);

            if (result) {
                // Đặt hàng thành công
                new CartDAO().clearCart(user.getUserID());
                session.removeAttribute("cart");
                response.sendRedirect("home?checkoutSuccess=1");
            } else {
                request.setAttribute("error", "Checkout Failed! Please try again.");
                request.getRequestDispatcher("/views/checkout.jsp").forward(request, response);
            }
        } else {
            response.sendRedirect("home");
        }
    }
}
