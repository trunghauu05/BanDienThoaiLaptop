<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Checkout - TechHub">

    <div class="row">
        <div class="col-md-7">
            <h4 class="mb-3">Billing address</h4>
            <form action="checkout" method="post" class="needs-validation">
                <div class="row g-3">
                    <div class="col-12">
                        <label for="fullname" class="form-label">Full Name</label>
                        <input type="text" class="form-control" id="fullname" name="fullname" value="" placeholder="Enter recipient's name" required>
                    </div>

                    <div class="col-12">
                        <label for="email" class="form-label">Email</label>
                        <input type="email" class="form-control" id="email" value="${sessionScope.account.email}" readonly>
                    </div>

                    <div class="col-12">
                        <label for="address" class="form-label">Address</label>
                        <input type="text" class="form-control" id="address" name="address" placeholder="1234 Main St" required>
                    </div>

                    <div class="col-12">
                        <label for="phone" class="form-label">Phone Number</label>
                        <input type="text" class="form-control" id="phone" name="phone" placeholder="0905..." required>
                    </div>
                </div>

                <hr class="my-4">

                <h4 class="mb-3">Payment</h4>
                <div class="my-3">
                    <div class="form-check">
                        <input id="cod" name="paymentMethod" type="radio" class="form-check-input" checked required>
                        <label class="form-check-label" for="cod">Cash on Delivery (COD)</label>
                    </div>
                    <div class="form-check">
                        <input id="banking" name="paymentMethod" type="radio" class="form-check-input" disabled>
                        <label class="form-check-label" for="banking">Bank Transfer (Updating...)</label>
                    </div>
                </div>

                <hr class="my-4">

                <p class="text-danger fw-bold">${error}</p>

                <button class="w-100 btn btn-primary btn-lg" type="submit">Place Order</button>
            </form>
        </div>

        <div class="col-md-5">
            <h4 class="d-flex justify-content-between align-items-center mb-3">
                <span class="text-primary">Your cart</span>
                <span class="badge bg-primary rounded-pill">${sessionScope.cart.size()}</span>
            </h4>
            <ul class="list-group mb-3">
                <c:forEach items="${sessionScope.cart}" var="item">
                    <li class="list-group-item d-flex justify-content-between lh-sm">
                        <div>
                            <h6 class="my-0">${item.product.name}</h6>
                            <small class="text-muted">Qty: ${item.quantity}</small>
                        </div>
                        <span class="text-muted">
                            <fmt:formatNumber value="${item.product.price * item.quantity}" type="currency" currencySymbol="VND"/>
                        </span>
                    </li>
                </c:forEach>

                <li class="list-group-item d-flex justify-content-between bg-light">
                    <div class="text-success">
                        <h6 class="my-0">Promo code</h6>
                        <small>NONE</small>
                    </div>
                    <span class="text-success">−0 VND</span>
                </li>

                <li class="list-group-item d-flex justify-content-between">
                    <span>Total (VND)</span>
                    <strong><fmt:formatNumber value="${totalMoney}" type="currency" currencySymbol="VND"/></strong>
                </li>
            </ul>
        </div>
    </div>
</t:layout>