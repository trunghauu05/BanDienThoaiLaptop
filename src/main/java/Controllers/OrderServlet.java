package Controllers;

import DALs.OrderDAO;
import Models.Order;
import Models.OrderDetail;
import Models.User;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Logic check User null đã được xử lý ở Filter, nhưng vẫn cần check để đảm bảo logic
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("account");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String idRaw = request.getParameter("id");
        if (idRaw != null) {
            doGetDetail(request, response, user);
        } else {
            doGetRead(request, response, user);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Giữ nguyên logic cũ của bạn (gọi lại doGet)
        doGet(request, response);
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetDetail(HttpServletRequest request, HttpServletResponse response, User user) throws IOException, ServletException {
        OrderDAO orderDAO = new OrderDAO();
        try {
            int orderId = Integer.parseInt(request.getParameter("id"));
            Order order = orderDAO.getOrderByID(orderId);

            // Bảo mật: Chỉ cho xem nếu đơn hàng thuộc về user đó
            if (order != null && order.getUserID() == user.getUserID()) {
                List<OrderDetail> details = orderDAO.getOrderDetails(orderId);
                request.setAttribute("order", order);
                request.setAttribute("details", details);
                request.getRequestDispatcher("/views/orderDetail.jsp").forward(request, response);
            } else {
                response.sendRedirect("order");
            }
        } catch (NumberFormatException e) {
            response.sendRedirect("order");
        }
    }

    private void doGetRead(HttpServletRequest request, HttpServletResponse response, User user) throws IOException, ServletException {
        OrderDAO orderDAO = new OrderDAO();
        List<Order> orders = orderDAO.getOrdersByUserID(user.getUserID());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/views/order.jsp").forward(request, response);
    }
}
