<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<t:layout pageTitle="Add product - JSP Shop">
    <h2 class="mb-4">Add Product</h2>
    <form action="${pageContext.request.contextPath}/admin/product?action=add" method="post" class="col-md-4">
        <div class="mb-3">
            <label for="name" class="form-label">Name</label>
            <input type="text" id="name" name="name" class="form-control" required>
        </div>
        <div class="mb-3">
            <label for="description" class="form-label">Description</label>
            <input type="text" id="description" name="description" class="form-control" required>
        </div>
        <div class="mb-3">
            <label for="price" class="form-label">Price</label>
            <input type="number" id="price" name="price" class="form-control" min="0" step="1000" required>
            <div class="invalid-feedback">Vui lòng nh?p giá ti?n h?p l? (s? d??ng).</div>
        </div>
        <div class="mb-3">
            <label for="quantity" class="form-label">Quantity</label>
            <input type="number" id="quantity" name="quantity" class="form-control" min="0" required>
            <div class="invalid-feedback">Vui lòng nh?p s? l??ng h?p l? (s? nguyên d??ng).</div>
        </div>
        <div class="mb-3">
            <label for="categoryId" class="form-label">Category</label>
            <select name="categoryId" id="categoryId" class="form-select" required>
                <c:forEach items="${categories}" var="c">
                    <option value="${c.categoryID}">${c.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="mb-3">
            <label for="img" class="form-label">Image</label>
            <input type="text" id="img" name="img" class="form-control" required>
        </div>
        <button type="submit" class="btn btn-primary">Add Product</button>
        <button type="reset" class="btn btn-outline-primary">Clear</button>
        <a href="${pageContext.request.contextPath}/admin/product" class="btn btn-outline-primary">Back</a>

        <p style="color:red;">${error != null ? error : ""}</p>
    </form>
</t:layout>