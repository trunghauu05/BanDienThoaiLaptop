package Controllers;

import DALs.UserDAO;
import Models.User;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Lấy dữ liệu từ form
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPass = request.getParameter("confirmPass");
        String fullName = request.getParameter("fullname");
        String email = request.getParameter("email");

        UserDAO userDAO = new UserDAO();
        String error = "";

        // --- VALIDATION (KIỂM TRA DỮ LIỆU) ---
        // 2.1. Full Name: Chỉ nhận chữ và khoảng trắng (Hỗ trợ tiếng Việt)
        if (fullName == null || !fullName.matches("^[\\p{L}\\s]+$")) {
            error = "Full Name chỉ được chứa chữ cái và khoảng trắng!";
        } // 2.2. Email: Phải có @, trước và sau @ phải có ký tự
        else if (email == null || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            error = "Email không hợp lệ! Ví dụ: example@gmail.com";
        } // 2.3. KIỂM TRA EMAIL ĐÃ TỒN TẠI CHƯA (Mới thêm)
        else if (userDAO.checkEmailExist(email)) {
            error = "Email này đã được sử dụng! Vui lòng chọn email khác.";
        } // 2.4. Username: Không được để trống
        else if (username == null || username.trim().isEmpty()) {
            error = "Username không được để trống!";
        } // 2.5. Kiểm tra Username đã tồn tại chưa
        else if (userDAO.checkUsernameExist(username)) {
            error = "Username này đã tồn tại! Vui lòng chọn tên khác.";
        } // 2.6. Password: >= 8 ký tự, KHÔNG chứa khoảng trắng
        else if (password == null || password.length() < 8 || password.contains(" ")) {
            error = "Mật khẩu phải có ít nhất 8 ký tự và KHÔNG chứa khoảng trắng!";
        } // 2.7. Confirm Password
        else if (!password.equals(confirmPass)) {
            error = "Mật khẩu xác nhận không khớp!";
        }

        // --- XỬ LÝ KẾT QUẢ ---
        if (error.length() > 0) {
            // NẾU CÓ LỖI:
            request.setAttribute("error", error);

            // 👇 QUAN TRỌNG: Gửi lại dữ liệu cũ để người dùng không phải nhập lại từ đầu
            request.setAttribute("username", username);
            request.setAttribute("fullname", fullName);
            request.setAttribute("email", email);
            // (Không gửi lại password vì lý do bảo mật)

            request.getRequestDispatcher("/views/register.jsp").forward(request, response);
        } else {
            // NẾU KHÔNG LỖI: Tiến hành đăng ký
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(password); // Nên mã hóa MD5/SHA-256 ở đây nếu cần
            newUser.setFullName(fullName);
            newUser.setEmail(email);
            newUser.setRole("User"); // Mặc định là User thường

            if (userDAO.register(newUser)) {
                // Đăng ký thành công -> Chuyển sang trang Login
                response.sendRedirect(request.getContextPath() + "/login?registerSuccess=1");
            } else {
                request.setAttribute("error", "Lỗi hệ thống! Vui lòng thử lại sau.");
                request.getRequestDispatcher("/views/register.jsp").forward(request, response);
            }
        }
    }
}
