<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Manage Products - TechHub Admin">

    <div class="d-flex justify-content-between align-items-center mb-4 border-bottom pb-3">
        <h2>
            Manage Products <span class="badge bg-warning text-dark fs-6">Admin Area</span>
        </h2>
        <div class="d-flex gap-2">

            <a href="${pageContext.request.contextPath}/admin/product?action=add" class="btn btn-success">
                <i class="fa-solid fa-plus"></i> Add New Product
            </a>

        </div>
    </div>

    <c:if test="${not empty param.error}">
        <div class="alert alert-danger">An error occurred while processing your request.</div>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-body p-0">
            <table class="table table-hover table-striped mb-0">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Image</th>
                        <th>Name</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Category</th>
                        <th class="text-center">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${products}">
                        <tr class="align-middle">
                            <td>${p.productID}</td>
                            <td>
                                <img src="${pageContext.request.contextPath}/assets/images/${p.image}" 
                                     alt="${p.name}" width="50" height="50" style="object-fit: cover;" class="rounded border">
                            </td>
                            <td class="fw-bold">${p.name}</td>
                            <td class="text-success">
                                <fmt:formatNumber value="${p.price}" type="currency" currencySymbol="VND"/>
                            </td>
                            <td>
                                <span class="badge ${p.quantity > 0 ? 'bg-primary' : 'bg-danger'}">
                                    ${p.quantity}
                                </span>
                            </td>
                            <td>
                                <span class="badge bg-info text-dark">${p.categoryName}</span>
                            </td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/admin/product?action=update&id=${p.productID}" class="btn btn-sm btn-warning me-1">
                                    <i class="fa-solid fa-pen"></i>
                                </a>

                                <form action="${pageContext.request.contextPath}/admin/product" method="post" class="d-inline" onsubmit="return confirm('Are you sure you want to delete this product?');">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${p.productID}">
                                    <button type="submit" class="btn btn-sm btn-danger">
                                        <i class="fa-solid fa-trash"></i>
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