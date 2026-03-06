<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<t:layout pageTitle="Update Product - JSP Shop">
    <h2 class="mb-4">Update Product</h2>
    <form action="${pageContext.request.contextPath}/admin/product" method="post" class="col-md-4">

        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${product.productID}">



        <div class="mb-3">
            <label for="id" class="form-label">Id</label>
            <input type="text" class="form-control" value="${product.productID}" disabled>
        </div>

        <div class="mb-3">
            <label for="name" class="form-label">Name</label>
            <input type="text" id="name" name="name" class="form-control" value="${product.getName()}" required>
        </div>

        <div class="mb-3">
            <label for="description" class="form-label">Description</label>
            <input type="text" id="description" name="description" class="form-control" value="${product.getDescription()}" required>
        </div>

        <div class="mb-3">
            <label for="price" class="form-label">Price</label>
            <input type="text" id="price" name="price" class="form-control" value="${product.getPrice()}" required>
        </div>

        <div class="mb-3">
            <label for="quantity" class="form-label">Quantity</label>
            <input type="number" id="quantity" name="quantity" class="form-control" value="${product.getQuantity()}" min="0" required>
        </div>
        <div class="mb-3">
            <label for="categoryId" class="form-label">Category</label>
            <select name="categoryId" id="categoryId" class="form-select" required>
                <c:forEach items="${categories}" var="c">
                    <%-- Logic: N?u ID c?a lo?i này == ID lo?i c?a s?n ph?m -> Thì thêm ch? 'selected' --%>
                    <option value="${c.categoryID}" ${c.categoryID == product.categoryID ? 'selected' : ''}>
                        ${c.name}
                    </option>
                </c:forEach>
            </select>
        </div>
        <div class="mb-3">
            <label for="img" class="form-label">Image</label>
            <input type="text" id="img" name="img" class="form-control" value="${product.getImage()}" required>
        </div>

        <button type="submit" class="btn btn-primary">Update Product</button>
        <button type="reset" class="btn btn-outline-primary">Revert</button>
        <a href="${pageContext.request.contextPath}/admin/product" class="btn btn-outline-primary">Back</a>

        <p style="color:red;">${param.error != null ? "Update failed!" : ""}</p>
    </form>

</t:layout>