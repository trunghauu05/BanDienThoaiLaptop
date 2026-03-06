package DALs;

import Models.User;
import Utils.DBContext;
import Utils.SecurityUtils;
import java.sql.*;

public class UserDAO extends DBContext {

    // Login: Có sử dụng khối finally để đóng kết nối (chuẩn)
    public User login(String username, String password) {
        String sql = "SELECT * FROM Users WHERE Username = ? AND Password = ? AND IsActive = 1";
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            ps = connection.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            rs = ps.executeQuery();
            if (rs.next()) {
                return mapUser(rs); // Dùng hàm mapUser
            }
        } catch (SQLException e) {
            System.out.println("Login Error: " + e.getMessage());
        } finally {
            // Đóng kết nối gọn gàng
            closeResources(rs, ps);
        }
        return null;
    }

    // Register: Giữ nguyên logic (không cần map)
    public boolean register(User user) {
        String sql = "INSERT INTO Users(Username, Password, Email, FullName, Role, IsActive) VALUES(?,?,?,?,?,1)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) { // Dùng try-with-resources để tự đóng ps
            ps.setString(1, user.getUsername());
            ps.setString(2, SecurityUtils.hashPassword(user.getPassword()));
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getFullName());
            ps.setString(5, "User");
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Register Error: " + e.getMessage());
        }
        return false;
    }

    // Check Exist: Giữ nguyên logic (không cần map)
    public boolean checkUsernameExist(String username) {
        String sql = "SELECT UserID FROM Users WHERE Username = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Check Username Error: " + e.getMessage());
        }
        return false;
    }
    public boolean checkEmailExist(String email) {
        String sql = "SELECT * FROM Users WHERE Email = ?"; // Đảm bảo tên cột Email đúng với DB của bạn
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                // Nếu có kết quả trả về -> Email đã tồn tại
                if (rs.next()) {
                    return true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Check Email Exist Error: " + e.getMessage());
        }
        return false;
    }

    // --- HELPER METHOD (Phong cách của thầy) ---
    private User mapUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getInt("UserID"),
                rs.getString("Username"),
                rs.getString("Password"),
                rs.getString("Email"),
                rs.getString("FullName"),
                rs.getString("Role"),
                rs.getBoolean("IsActive")
        );
    }

    // Hàm đóng tài nguyên chung (đặt tạm ở đây để hỗ trợ login)
    private void closeResources(ResultSet rs, PreparedStatement ps) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (connection != null && !connection.isClosed()) {
                connection.close(); // Đóng connection nếu cần
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
