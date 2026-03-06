package DALs;

import Models.Product;
import Utils.DBContext;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO extends DBContext {

    public ProductDAO() {
        super();
    }

    // 1. Hàm lấy tất cả sản phẩm
    public List<Product> getAllProducts() {
        List<Product> listProducts = new ArrayList<>();
        String query = "SELECT p.*, c.Name as CatName "
                + "FROM Products p "
                + "JOIN Categories c ON p.CategoryID = c.CategoryID";

        try (PreparedStatement ps = connection.prepareStatement(query); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                // 1. Vẫn dùng hàm map cũ để lấy thông tin cơ bản
                Product p = mapProduct(rs);

                // 2. 👇 Lấy thêm cái tên Category gán vào biến mới tạo
                p.setCategoryName(rs.getString("CatName"));

                listProducts.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Get All Products Error: " + e.getMessage());
        }
        return listProducts;
    }

    // 2. Hàm tìm kiếm và Lọc
    public List<Product> searchProducts(String keyword, int categoryID) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM Products WHERE 1=1";
        if (keyword != null && !keyword.isEmpty()) {
            sql += " AND Name LIKE ?";
        }
        if (categoryID > 0) {
            sql += " AND CategoryID = ?";
        }

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int index = 1;
            if (keyword != null && !keyword.isEmpty()) {
                ps.setString(index++, "%" + keyword + "%");
            }
            if (categoryID > 0) {
                ps.setInt(index++, categoryID);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapProduct(rs)); // Dùng hàm mapProduct
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Products Error: " + e.getMessage());
        }
        return list;
    }

    // 3. Hàm lấy sản phẩm theo ID
    public Product getProductByID(int id) {
        String query = "SELECT * FROM Products WHERE ProductID = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs); // Dùng hàm mapProduct
                }
            }
        } catch (SQLException e) {
            System.out.println("GetProductById error: " + e.getMessage());
        }
        return null;
    }

    // 4. Hàm tạo sản phẩm mới (Thay thế CreateProduct)
    public boolean insertProduct(Product p) {
        String query = "INSERT INTO Products (name, description, price, quantity, image, CategoryID, CreatedDate)\n"
                + "VALUES (?, ?, ?, ?, ?, ?, GETDATE());";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getDescription());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getQuantity());
            ps.setString(5, p.getImage());
            ps.setInt(6, p.getCategoryID());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Insert Product Error: " + e.getMessage());
        }
        return false;
    }

    // 5. Hàm cập nhật sản phẩm (Thay thế UpdateProductById)
    public boolean updateProduct(Product p) {
        String sql = "UPDATE Products SET Name=?, Price=?, Description=?, Quantity=?, Image=?, CategoryID=? WHERE ProductID=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setString(3, p.getDescription());
            ps.setInt(4, p.getQuantity());
            ps.setString(5, p.getImage());
            ps.setInt(6, p.getCategoryID());
            ps.setInt(7, p.getProductID());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
        return false;
    }

    // 6. Hàm xóa sản phẩm (Thay thế DeleteProductById)
    public boolean deleteProduct(int productID) {
        // 1. Định nghĩa các câu lệnh SQL
        String sqlCart = "DELETE FROM CartItems WHERE ProductID = ?";   // Xóa khỏi giỏ hàng
        String sqlOrder = "DELETE FROM OrderDetails WHERE ProductID = ?"; // Xóa khỏi đơn hàng
        String sqlProduct = "DELETE FROM Products WHERE ProductID = ?";   // Xóa sản phẩm
        boolean result = false;
        try {
            // 2. Tắt chế độ tự động lưu (Quan trọng!)
            // Để nếu có lỗi ở bất kỳ bước nào, nó sẽ không xóa lung tung
            connection.setAutoCommit(false);
            // --- BƯỚC 1: Xóa trong Giỏ hàng trước ---
            try (PreparedStatement ps1 = connection.prepareStatement(sqlCart)) {
                ps1.setInt(1, productID);
                ps1.executeUpdate();
            }
            // --- BƯỚC 2: Xóa trong Đơn hàng ---
            try (PreparedStatement ps2 = connection.prepareStatement(sqlOrder)) {
                ps2.setInt(1, productID);
                ps2.executeUpdate();
            }
            // --- BƯỚC 3: Xóa Sản phẩm chính ---
            try (PreparedStatement ps3 = connection.prepareStatement(sqlProduct)) {
                ps3.setInt(1, productID);
                int rowsAffected = ps3.executeUpdate();
                // Nếu xóa được dòng sản phẩm thì coi như thành công
                if (rowsAffected > 0) {
                    result = true;
                }
            }
            // 3. Nếu chạy mượt từ đầu đến cuối -> Lưu thay đổi (Commit)
            connection.commit();
        } catch (SQLException e) {
            // 4. Nếu có bất kỳ lỗi nào -> Hoàn tác tất cả (Rollback)
            // Để đảm bảo dữ liệu không bị xóa dở dang
            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            System.out.println("Delete Product Error: " + e.getMessage());
            return false;
        } finally {
            // 5. Bật lại chế độ tự động lưu cho các hàm khác dùng
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    // --- HELPER METHOD (Phong cách của thầy) ---
    private Product mapProduct(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("ProductID"),
                rs.getString("Name"),
                rs.getDouble("Price"),
                rs.getString("Description"),
                rs.getInt("Quantity"),
                rs.getString("Image"),
                rs.getInt("CategoryID"),
                rs.getDate("CreatedDate")
        );
    }
}
