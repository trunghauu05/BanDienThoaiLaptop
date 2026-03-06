<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Order #${order.orderID} Details">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>Order Details <small class="text-muted">#${order.orderID}</small></h2>
        <a href="order" class="btn btn-outline-secondary">Back to List</a>
    </div>

    <div class="row">
        <div class="col-md-4">
            <div class="card mb-4">
                <div class="card-header fw-bold">Receiver Info</div>
                <div class="card-body">
                    <p class="mb-1"><strong>Date:</strong> ${order.orderDate}</p>
                    <p class="mb-1"><strong>Status:</strong> ${order.status}</p>
                    <p class="mb-1"><strong>Address:</strong> ${order.address}</p>
                    <p class="mb-0"><strong>Phone:</strong> ${order.phone}</p>
                </div>
            </div>
        </div>

        <div class="col-md-8">
            <div class="card">
                <div class="card-header fw-bold">Order Items</div>
                <ul class="list-group list-group-flush">
                    <c:forEach items="${details}" var="d">
                        <li class="list-group-item d-flex justify-content-between align-items-center">
                            <div class="d-flex align-items-center">
                                <img src="${pageContext.request.contextPath}/assets/images/${d.product.image}" 
                                     width="50" class="me-3 border rounded">
                                <div>
                                    <h6 class="mb-0">${d.product.name}</h6>
                                    <small class="text-muted">
                                        <fmt:formatNumber value="${d.price}" type="currency" currencySymbol="VND"/> x ${d.quantity}
                                    </small>
                                </div>
                            </div>
                            <span class="fw-bold">
                                <fmt:formatNumber value="${d.price * d.quantity}" type="currency" currencySymbol="VND"/>
                            </span>
                        </li>
                    </c:forEach>

                    <li class="list-group-item d-flex justify-content-between bg-light">
                        <strong class="fs-5">Total Amount</strong>
                        <strong class="fs-5 text-danger">
                            <fmt:formatNumber value="${order.totalMoney}" type="currency" currencySymbol="VND"/>
                        </strong>
                    </li>
                </ul>
            </div>
        </div>
    </div>
</t:layout>