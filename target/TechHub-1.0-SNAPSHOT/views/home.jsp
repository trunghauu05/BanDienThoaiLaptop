<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="TechHub - Home Page">
    <c:if test="${param.checkoutSuccess != null}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            <strong>Success!</strong> Your order has been placed successfully. Thank you for shopping with TechHub!
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>


    <div class="row">
        <div class="col-md-3">
            <div class="list-group mb-4">
                <a href="home" class="list-group-item list-group-item-action active bg-dark border-dark">All Products</a>

                <c:forEach items="${categories}" var="c">
                    <a href="home?categoryId=${c.categoryID}" class="list-group-item list-group-item-action">
                        ${c.name}
                    </a>
                </c:forEach>

            </div>
        </div>

        <div class="col-md-9">
            <h3 class="mb-3">Products</h3>
            <div class="row row-cols-1 row-cols-md-3 g-4">
                <div class="row mt-4">
                    <div class="col-12">
                        <nav aria-label="Page navigation">
                            <ul class="pagination justify-content-center">

                                <c:if test="${currentPage > 1}">
                                    <li class="page-item">
                                        <a class="page-link" href="home?page=${currentPage - 1}&categoryId=${currentCategory}" aria-label="Previous">
                                            <span aria-hidden="true">&laquo;</span>
                                        </a>
                                    </li>
                                </c:if>

                                <c:forEach begin="1" end="${totalPages}" var="i">
                                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                                        <a class="page-link" href="home?page=${i}&categoryId=${currentCategory}">${i}</a>
                                    </li>
                                </c:forEach>

                                <c:if test="${currentPage < totalPages}">
                                    <li class="page-item">
                                        <a class="page-link" href="home?page=${currentPage + 1}&categoryId=${currentCategory}" aria-label="Next">
                                            <span aria-hidden="true">&raquo;</span>
                                        </a>
                                    </li>
                                </c:if>

                            </ul>
                        </nav>
                    </div>
                </div>
                <c:if test="${empty products}">
                    <div class="alert alert-warning w-100">No products found.</div>
                </c:if>

                <c:forEach items="${products}" var="p">
                    <div class="col">
                        <div class="card h-100 shadow-sm product-card">

                            <a href="home?action=detail&id=${p.productID}" class="text-decoration-none text-dark">
                                <img src="${pageContext.request.contextPath}/assets/images/${p.image}" class="card-img-top p-3" alt="${p.name}" style="height: 200px; object-fit: contain;">
                            </a>

                            <div class="card-body d-flex flex-column">
                                <a href="home?action=detail&id=${p.productID}" class="text-decoration-none text-dark">
                                    <h5 class="card-title text-truncate" title="${p.name}">${p.name}</h5>
                                </a>

                                <p class="card-text text-danger fw-bold">
                                    <fmt:formatNumber value="${p.price}" type="currency" currencySymbol="VND"/>
                                </p>
                                <p class="card-text small text-muted text-truncate">${p.description}</p>

                                <div class="mt-auto">
                                    <form action="${pageContext.request.contextPath}/cart" method="post">
                                        <input type="hidden" name="action" value="add">
                                        <input type="hidden" name="id" value="${p.productID}">
                                        <button class="btn btn-primary w-100">
                                            <i class="fa-solid fa-cart-plus"></i> Add to Cart
                                        </button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</t:layout>