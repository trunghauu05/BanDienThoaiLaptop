package Models;

import java.sql.Date;

public class Order {

    private int orderID;
    private int userID;
    private String userName; // <-- THÊM MỚI (Để hiển thị tên khách hàng)
    private Date orderDate;
    private double totalMoney;
    private String status;
    private String address;
    private String phone;

    public Order() {
    }

    // Constructor đầy đủ
    public Order(int orderID, int userID, String userName, Date orderDate, double totalMoney, String status, String address, String phone) {
        this.orderID = orderID;
        this.userID = userID;
        this.userName = userName;
        this.orderDate = orderDate;
        this.totalMoney = totalMoney;
        this.status = status;
        this.address = address;
        this.phone = phone;
    }

    // Constructor cũ (giữ lại để code cũ không lỗi, nhưng ta bổ sung userName = "")
    public Order(int orderID, int userID, Date orderDate, double totalMoney, String status, String address, String phone) {
        this(orderID, userID, "", orderDate, totalMoney, status, address, phone);
    }

    // Getters and Setters
    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    // Getter/Setter cho UserName
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalMoney() {
        return totalMoney;
    }

    public void setTotalMoney(double totalMoney) {
        this.totalMoney = totalMoney;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
