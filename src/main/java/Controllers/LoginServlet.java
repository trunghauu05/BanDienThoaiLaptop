package Controllers;

import DALs.UserDAO;
import Models.User;
import Utils.SecurityUtils;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 1. Mã hóa mật khẩu nhập vào trước khi so sánh với DB
        // Lưu ý: Nếu DB bạn đang lưu pass thường (ví dụ '123456'), bạn cần chạy câu lệnh SQL update bên dưới
        // String hashedPassword = SecurityUtils.hashPassword(password); 
        // TẠM THỜI ĐỂ PASS THƯỜNG ĐỂ BẠN TEST VỚI DỮ LIỆU CŨ, SAU NÀY MỞ COMMENT DÒNG TRÊN
//        String hashedPassword = password;
        String hashedPassword = Utils.SecurityUtils.hashPassword(password);
        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(username, hashedPassword);

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("account", user);

            // --- ĐOẠN CODE MỚI THÊM VÀO ---
            DALs.CartDAO cartDAO = new DALs.CartDAO();

            // Tải giỏ hàng mới nhất từ DB lên Session
            List<Models.CartItem> userCart = cartDAO.getCartByUserID(user.getUserID());
            session.setAttribute("cart", userCart);
            // -------------------------------

            if ("Admin".equalsIgnoreCase(user.getRole())) {
                response.sendRedirect(request.getContextPath() + "/admin/product");
            } else {
                response.sendRedirect(request.getContextPath() + "/home");
            }
        } else {
            // --- TRƯỜNG HỢP 2: ĐĂNG NHẬP THẤT BẠI (Code cũ thiếu đoạn này) ---
            // 1. Gán thông báo lỗi
            request.setAttribute("error", "Invalid Username or Password!");
            // 2. Quay lại trang Login để hiện lỗi
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }
}
