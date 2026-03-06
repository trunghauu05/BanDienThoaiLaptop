package Controllers;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleLogout(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        handleLogout(request, response);
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        Models.User user = (Models.User) session.getAttribute("account");
        List<Models.CartItem> cart = (List<Models.CartItem>) session.getAttribute("cart");

        // Lưu giỏ hàng vào DB trước khi hủy Session
        if (user != null && cart != null) {
            new DALs.CartDAO().saveCartToDB(user.getUserID(), cart);
        }

        session.invalidate(); // Hủy toàn bộ session
        response.sendRedirect(request.getContextPath() + "/home");
    }
}
