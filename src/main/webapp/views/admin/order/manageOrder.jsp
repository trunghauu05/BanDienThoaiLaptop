<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Manage Orders - Admin">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2><i class="fa-solid fa-list-check"></i> Order Management</h2>
        <a href="${pageContext.request.contextPath}/admin/product" class="btn btn-secondary">
            <i class="fa-solid fa-box"></i> Manage Products
        </a>
    </div>

    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover table-striped mb-0">
                <thead class="bg-dark text-white">
                    <tr>
                        <th>ID</th>
                        <th>Customer</th>
                        <th>Date</th>
                        <th>Total</th>
                        <th>Status</th>
                        <th>Info</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach var="o" items="${orders}">
                    <tr>
                        <td>#${o.orderID}</td>
                        <td class="fw-bold text-primary">${o.userName}</td>
                        <td>${o.orderDate}</td>
                        <td class="fw-bold text-danger">
                    <fmt:formatNumber value="${o.totalMoney}" type="currency" currencySymbol="VND"/>
                    </td>
                    <td>
                        <span class="badge ${o.status == 'Pending' ? 'bg-warning text-dark' : 'bg-success'}">
                            ${o.status}
                        </span>
                    </td>
                    <td>
                        <small>
                            Addr: ${o.address} <br>
                            Phone: ${o.phone}
                        </small>
                    </td>
                    <td>
                        <form action="order" method="post" onsubmit="return confirm('WARNING: Are you sure you want to delete Order #${o.orderID}?');">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="id" value="${o.orderID}">
                            <button class="btn btn-sm btn-danger">
                                <i class="fa-solid fa-trash"></i> Delete
                            </button>
                        </form>
                    </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</t:layout>