<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="My Orders - TechHub">
    <h2 class="mb-4">My Order History</h2>

    <c:if test="${empty orders}">
        <div class="alert alert-info">You haven't placed any orders yet.</div>
    </c:if>

    <c:if test="${not empty orders}">
        <table class="table table-hover border">
            <thead class="table-dark">
                <tr>
                    <th>Order ID</th>
                    <th>Date</th>
                    <th>Total</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <c:forEach items="${orders}" var="o">
                <tr>
                    <td>#${o.orderID}</td>
                    <td>${o.orderDate}</td>
                    <td class="fw-bold text-success">
                <fmt:formatNumber value="${o.totalMoney}" type="currency" currencySymbol="VND"/>
                </td>
                <td>
                    <span class="badge ${o.status == 'Pending' ? 'bg-warning text-dark' : 'bg-success'}">
                        ${o.status}
                    </span>
                </td>
                <td>
                    <a href="order?id=${o.orderID}" class="btn btn-sm btn-outline-primary">View Details</a>
                </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
</t:layout>