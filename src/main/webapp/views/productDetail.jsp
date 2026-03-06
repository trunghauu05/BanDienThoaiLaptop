<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="${product.name} - TechHub">

    <div class="row">
        <div class="col-md-3">
            <div class="list-group mb-4">
                <a href="home" class="list-group-item list-group-item-action bg-dark text-white border-dark">
                    <i class="fa-solid fa-arrow-left"></i> Back to Home
                </a>
                <c:forEach items="${categories}" var="c">
                    <a href="home?categoryId=${c.categoryID}" class="list-group-item list-group-item-action">
                        ${c.name}
                    </a>
                </c:forEach>
            </div>
        </div>

        <div class="col-md-9">
            <div class="card shadow-sm border-0">
                <div class="row g-0">
                    <div class="col-md-5 p-3 d-flex align-items-center justify-content-center bg-light">
                        <img src="${pageContext.request.contextPath}/assets/images/${product.image}" 
                             class="img-fluid rounded-start" alt="${product.name}" 
                             style="max-height: 400px;">
                    </div>

                    <div class="col-md-7">
                        <div class="card-body p-4">
                            <h2 class="card-title fw-bold mb-3">${product.name}</h2>

                            <h3 class="text-danger mb-3">
                                <fmt:formatNumber value="${product.price}" type="currency" currencySymbol="VND"/>
                            </h3>

                            <p class="card-text mb-4 text-muted">
                                ${product.description}
                            </p>

                            <ul class="list-unstyled mb-4">
                                <li><strong>Availability:</strong> 
                                    <span class="${product.quantity > 0 ? 'text-success' : 'text-danger'}">
                                        ${product.quantity > 0 ? 'In Stock' : 'Out of Stock'} (${product.quantity} units)
                                    </span>
                                </li>
                                <li><strong>Condition:</strong> New</li>
                            </ul>

                            <hr>

                            <form action="${pageContext.request.contextPath}/cart" method="post" class="d-flex align-items-center gap-3">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="id" value="${product.productID}">

                                <div class="input-group" style="width: 130px;">
                                    <span class="input-group-text">Qty</span>
                                    <input type="number" name="quantity" class="form-control text-center" value="1" min="1" max="${product.quantity}">
                                </div>

                                <button class="btn btn-primary btn-lg flex-grow-1" ${product.quantity == 0 ? 'disabled' : ''}>
                                    <i class="fa-solid fa-cart-plus"></i> Add to Cart
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</t:layout>