<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Your Shopping Cart">

    <h2 class="mb-4">Shopping Cart</h2>

    <c:if test="${empty sessionScope.cart}">
        <div class="alert alert-info text-center">
            Your cart is empty. <a href="${pageContext.request.contextPath}/home" class="alert-link">Continue Shopping</a>
        </div>
    </c:if>

    <c:if test="${not empty sessionScope.cart}">
        <div class="row">
            <div class="col-md-9">
                <table class="table align-middle">
                    <thead class="table-light">
                        <tr>
                            <th>Product</th>
                            <th>Price</th>
                            <th>Quantity</th>
                            <th>Total</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${sessionScope.cart}" var="item">
                            <tr>
                                <td>
                                    <div class="d-flex align-items-center">
                                        <img src="${pageContext.request.contextPath}/assets/images/${item.product.image}" 
                                             alt="${item.product.name}" style="width: 50px; height: 50px; object-fit: contain;" class="me-3">
                                        <div>
                                            <h6 class="mb-0">${item.product.name}</h6>
                                        </div>
                                    </div>
                                </td>
                                <td><fmt:formatNumber value="${item.product.price}" type="currency" currencySymbol="VND"/></td>
                                <td>
                                    <form action="cart" method="post" class="d-flex" style="width: 100px;">
                                        <input type="hidden" name="action" value="update">
                                        <input type="hidden" name="id" value="${item.product.productID}">
                                        <input type="number" name="quantity" value="${item.quantity}" min="1" class="form-control form-control-sm me-1" onchange="this.form.submit()">
                                    </form>
                                </td>
                                <td class="fw-bold">
                                    <fmt:formatNumber value="${item.product.price * item.quantity}" type="currency" currencySymbol="VND"/>
                                </td>
                                <td>
                                    <form action="cart" method="post">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="id" value="${item.product.productID}">
                                        <button class="btn btn-sm btn-outline-danger"><i class="fa-solid fa-trash"></i></button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <div class="col-md-3">
                <div class="card shadow-sm">
                    <div class="card-body">
                        <h5 class="card-title">Order Summary</h5>
                        <hr>
                        <div class="d-flex justify-content-between mb-3">
                            <span>Total:</span>
                            <strong class="text-danger fs-5">
                                <fmt:formatNumber value="${totalMoney}" type="currency" currencySymbol="VND"/>
                            </strong>
                        </div>

                        <a href="${pageContext.request.contextPath}/checkout" class="btn btn-success w-100">
                            Proceed to Checkout
                        </a>

                        <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-secondary w-100 mt-2">
                            Continue Shopping
                        </a>

                        <a href="${pageContext.request.contextPath}/order" class="btn btn-outline-info w-100 mt-2">
                            <i class="fa-solid fa-clipboard-list"></i> My Order History
                        </a>

                    </div>
                </div>
            </div>
        </c:if>
    </t:layout>