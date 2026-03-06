package DALs;

import Models.CartItem;
import Models.User;
import Models.Product;
import Models.Order;
import Models.OrderDetail;
import Utils.DBContext;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class OrderDAO extends DBContext {

    // 1. Lấy Orders theo UserID
    public List<Order> getOrdersByUserID(int userID) {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT * FROM Orders WHERE UserID = ? ORDER BY OrderDate DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapOrder(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Get Orders Error: " + e.getMessage());
        }
        return list;
    }

    // 2. Lấy thông tin 1 đơn hàng cụ thể
    public Order getOrderByID(int orderID) {
        String sql = "SELECT * FROM Orders WHERE OrderID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, orderID);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapOrder(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Get Order By ID Error: " + e.getMessage());
        }
        return null;
    }

    // 3. Lấy chi tiết sản phẩm trong đơn hàng
    public List<OrderDetail> getOrderDetails(int orderID) {
        List<OrderDetail> list = new ArrayList<>();
        String sql = "SELECT d.*, p.Name, p.Image FROM OrderDetails d JOIN Products p ON d.ProductID = p.ProductID WHERE d.OrderID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, orderID);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapOrderDetail(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Get Details Error: " + e.getMessage());
        }
        return list;
    }

    // 4. Lấy tất cả Orders (cho Admin)
    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        String sql = "SELECT o.*, u.Username FROM Orders o JOIN Users u ON o.UserID = u.UserID ORDER BY o.OrderDate DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapOrderWithUsername(rs));
            }
        } catch (SQLException e) {
            System.out.println("Get All Orders Error: " + e.getMessage());
        }
        return list;
    }

    // 5. [ADMIN] Xóa đơn hàng (Dùng Transaction)
    public void deleteOrder(int orderID) {
        String sqlDetail = "DELETE FROM OrderDetails WHERE OrderID = ?";
        String sqlOrder = "DELETE FROM Orders WHERE OrderID = ?";

        PreparedStatement ps1 = null;
        PreparedStatement ps2 = null;

        try {
            connection.setAutoCommit(false); // Bắt đầu Transaction

            ps1 = connection.prepareStatement(sqlDetail);
            ps1.setInt(1, orderID);
            ps1.executeUpdate();

            ps2 = connection.prepareStatement(sqlOrder);
            ps2.setInt(1, orderID);
            ps2.executeUpdate();

            connection.commit(); // Chốt Transaction
        } catch (SQLException e) {
            System.out.println("Delete Order Error: " + e.getMessage());
            try {
                connection.rollback();
            } catch (Exception ex) {
            }
        } finally {
            try {
                if (ps1 != null) {
                    ps1.close();
                }
                if (ps2 != null) {
                    ps2.close();
                }
                connection.setAutoCommit(true); // Bật lại AutoCommit
            } catch (Exception ex) {
            }
        }
    }

    // 6. Hàm Checkout (Đặt hàng - Dùng Transaction)
    public boolean createOrder(User user, List<CartItem> cart, String address, String phone) {
        double totalMoney = cart.stream().mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity()).sum();

        String insertOrderSQL = "INSERT INTO Orders(UserID, OrderDate, TotalMoney, Status, Address, Phone) VALUES(?, GETDATE(), ?, 'Pending', ?, ?)";
        String insertDetailSQL = "INSERT INTO OrderDetails(OrderID, ProductID, Price, Quantity) VALUES(?, ?, ?, ?)";
        String updateStockSQL = "UPDATE Products SET Quantity = Quantity - ? WHERE ProductID = ?";

        try {
            connection.setAutoCommit(false);

            // Insert Orders
            try (PreparedStatement psOrder = connection.prepareStatement(insertOrderSQL, Statement.RETURN_GENERATED_KEYS)) {
                psOrder.setInt(1, user.getUserID());
                psOrder.setDouble(2, totalMoney);
                psOrder.setString(3, address);
                psOrder.setString(4, phone);
                psOrder.executeUpdate();

                ResultSet rsKeys = psOrder.getGeneratedKeys();
                int orderID = rsKeys.next() ? rsKeys.getInt(1) : 0;

                // Insert Details & Update Stock (Dùng Batch)
                try (PreparedStatement psDetail = connection.prepareStatement(insertDetailSQL); PreparedStatement psStock = connection.prepareStatement(updateStockSQL)) {

                    for (CartItem item : cart) {
                        psDetail.setInt(1, orderID);
                        psDetail.setInt(2, item.getProduct().getProductID());
                        psDetail.setDouble(3, item.getProduct().getPrice());
                        psDetail.setInt(4, item.getQuantity());
                        psDetail.addBatch();

                        psStock.setInt(1, item.getQuantity());
                        psStock.setInt(2, item.getProduct().getProductID());
                        psStock.addBatch();
                    }

                    psDetail.executeBatch();
                    psStock.executeBatch();
                }

                connection.commit();
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Checkout Error: " + e.getMessage());
            try {
                connection.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return false;
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // --- HELPER METHODS (Phong cách của thầy) ---
    private Order mapOrder(ResultSet rs) throws SQLException {
        return new Order(
                rs.getInt("OrderID"),
                rs.getInt("UserID"),
                rs.getDate("OrderDate"),
                rs.getDouble("TotalMoney"),
                rs.getString("Status"),
                rs.getString("Address"),
                rs.getString("Phone")
        );
    }

    private Order mapOrderWithUsername(ResultSet rs) throws SQLException {
        // Tái sử dụng mapOrder và set thêm Username
        Order order = mapOrder(rs);
        order.setUserName(rs.getString("Username"));
        return order;
    }

    private OrderDetail mapOrderDetail(ResultSet rs) throws SQLException {
        OrderDetail detail = new OrderDetail();
        detail.setDetailID(rs.getInt("DetailID"));
        detail.setOrderID(rs.getInt("OrderID"));
        detail.setProductID(rs.getInt("ProductID"));
        detail.setPrice(rs.getDouble("Price"));
        detail.setQuantity(rs.getInt("Quantity"));

        // Map thông tin sản phẩm (chỉ cần các thuộc tính cần thiết)
        Product p = new Product();
        p.setProductID(rs.getInt("ProductID"));
        p.setName(rs.getString("Name"));
        p.setImage(rs.getString("Image"));
        detail.setProduct(p);

        return detail;
    }
}
