package DALs;

import Models.Category;
import Utils.DBContext;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryDAO extends DBContext {

    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM Categories";
        try (PreparedStatement ps = connection.prepareStatement(sql); 
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapCategory(rs));
            }
        } catch (SQLException e) {
            System.out.println("Get Categories Error: " + e.getMessage());
        }
        return list;
    }

    // --- HELPER METHOD (Phong cách của thầy) ---
    private Category mapCategory(ResultSet rs) throws SQLException {
        return new Category(rs.getInt("CategoryID"), rs.getString("Name"));
    }
}
