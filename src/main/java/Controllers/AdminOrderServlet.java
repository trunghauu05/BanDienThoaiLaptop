package Controllers;

import DALs.OrderDAO;
import Models.Order;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminOrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Không cần check Admin vì đã có AdminFilter
        doGetRead(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Không cần check Admin vì đã có AdminFilter
        String action = request.getParameter("action");
        switch (action) {
            case "delete":
                doPostDelete(request, response);
                break;
            // Thêm các case khác (ví dụ: "updateStatus") nếu có
            default:
                response.sendRedirect("order");
                break;
        }
    }

    // --- CÁC HÀM XỬ LÝ THEO PHONG CÁCH CỦA THẦY ---
    private void doGetRead(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        OrderDAO dao = new OrderDAO();
        List<Order> list = dao.getAllOrders();

        request.setAttribute("orders", list);
        request.getRequestDispatcher("/views/admin/order/manageOrder.jsp").forward(request, response);
    }

    private void doPostDelete(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            OrderDAO dao = new OrderDAO();
            dao.deleteOrder(id);
        } catch (NumberFormatException e) {
            // Log lỗi hoặc báo lỗi nếu cần
        }
        // Xóa xong thì load lại trang
        response.sendRedirect("order");
    }
}
