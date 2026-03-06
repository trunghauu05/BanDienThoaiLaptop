package DALs;

import Models.CartItem;
import Models.Product;
import Utils.DBContext;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO extends DBContext {

    // 1. Lấy giỏ hàng của User từ DB
    public List<CartItem> getCartByUserID(int userID) {
        List<CartItem> list = new ArrayList<>();
        String sql = "SELECT c.ProductID, c.Quantity, p.Name, p.Price, p.Image "
                + "FROM CartItems c JOIN Products p ON c.ProductID = p.ProductID "
                + "WHERE c.UserID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapCartItem(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Load Cart Error: " + e.getMessage());
        }
        return list;
    }

    // 2. Lưu (Ghi đè) giỏ hàng hiện tại vào DB (Dùng Transaction)
    public void saveCartToDB(int userID, List<CartItem> cart) {
        String deleteSQL = "DELETE FROM CartItems WHERE UserID = ?";
        String insertSQL = "INSERT INTO CartItems(UserID, ProductID, Quantity) VALUES(?, ?, ?)";

        PreparedStatement psDelete = null;
        PreparedStatement psInsert = null;

        try {
            connection.setAutoCommit(false); // Bắt đầu Transaction

            // Xóa giỏ hàng cũ
            psDelete = connection.prepareStatement(deleteSQL);
            psDelete.setInt(1, userID);
            psDelete.executeUpdate();

            // Thêm lại các món mới (nếu giỏ không trống)
            if (cart != null && !cart.isEmpty()) {
                psInsert = connection.prepareStatement(insertSQL);
                for (CartItem item : cart) {
                    psInsert.setInt(1, userID);
                    psInsert.setInt(2, item.getProduct().getProductID());
                    psInsert.setInt(3, item.getQuantity());
                    psInsert.addBatch();
                }
                psInsert.executeBatch();
            }
            connection.commit(); // Chốt Transaction

        } catch (SQLException e) {
            System.out.println("Save Cart Error: " + e.getMessage());
            try {
                connection.rollback();
            } catch (SQLException ex) {
            }
        } finally {
            try {
                if (psDelete != null) {
                    psDelete.close();
                }
                if (psInsert != null) {
                    psInsert.close();
                }
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
            }
        }
    }

    public void clearCart(int userID) {
        String sql = "DELETE FROM CartItems WHERE UserID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userID);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Clear Cart Error: " + e.getMessage());
        }
    }

    // 3. Merge giỏ hàng (Khi User đang có giỏ hàng guest mà login vào)
    public void mergeCart(int userID, List<CartItem> sessionCart) {
        if (sessionCart == null || sessionCart.isEmpty()) {
            return;
        }

        List<CartItem> dbCart = getCartByUserID(userID);

        for (CartItem sItem : sessionCart) {
            boolean found = false;
            for (CartItem dItem : dbCart) {
                if (sItem.getProduct().getProductID() == dItem.getProduct().getProductID()) {
                    dItem.setQuantity(dItem.getQuantity() + sItem.getQuantity());
                    found = true;
                    break;
                }
            }
            if (!found) {
                dbCart.add(sItem);
            }
        }
        saveCartToDB(userID, dbCart);
    }

    // --- HELPER METHOD (Phong cách của thầy) ---
    private CartItem mapCartItem(ResultSet rs) throws SQLException {
        Product p = new Product();
        p.setProductID(rs.getInt("ProductID"));
        p.setName(rs.getString("Name"));
        p.setPrice(rs.getDouble("Price"));
        p.setImage(rs.getString("Image"));

        int quantity = rs.getInt("Quantity");
        return new CartItem(p, quantity);
    }
}
