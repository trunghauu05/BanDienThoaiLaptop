package Filters;

import Models.User;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
            FilterChain chain)
            throws IOException, ServletException {

        // 1. Ép kiểu request/response (Theo form thầy)
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession();

        // Option 1: Login URL 
        // (Kiểm tra xem user có đang cố vào trang login không để tránh lặp vô tận)
        String loginURI = req.getContextPath() + "/login";
        boolean loginRequest = req.getRequestURI().toLowerCase().contains(loginURI.toLowerCase());

        // Option 2: Resources 
        // (Kiểm tra xem có phải đang lấy ảnh/css/js trong thư mục assets không)
        boolean resourceRequest = req.getRequestURI().startsWith(req.getContextPath() + "/assets");

        // Option 3: Session Check (Thay thế đoạn Cookie của thầy bằng logic Session của bạn)
        boolean validAdmin = false;

        // Lấy đối tượng account từ session ra kiểm tra
        User user = (User) session.getAttribute("account");

        if (user != null) {
            // Logic cũ của bạn: Phải có user VÀ role phải là Admin
            if ("Admin".equals(user.getRole())) {
                validAdmin = true;
            }
        }

        // --- QUYẾT ĐỊNH CUỐI CÙNG (Theo form thầy) ---
        // Cho phép đi qua nếu: 
        // 1. Là Admin hợp lệ (validAdmin)
        // 2. HOẶC đang truy cập trang login (loginRequest)
        // 3. HOẶC đang tải tài nguyên ảnh/css (resourceRequest)
        if (validAdmin || loginRequest || resourceRequest) {
            chain.doFilter(request, response);
        } else {
            // Nếu không thỏa mãn điều kiện nào -> Đá về trang Login
            res.sendRedirect(loginURI);
        }
    }
}
