<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Delete product - JSP Shop">
    <h2 class="mb-4">Delete Product</h2>
    <form action="${pageContext.request.contextPath}/admin/product" method="post" class="col-md-4">
        <input type="hidden" name="action" value="update">
        <div class="mb-3">
            <label for="id" class="form-label">Id</label>
            <input type="text" id="id" name="id" class="form-control" readonly value="${product.productID}" >
        </div>

        <div class="mb-3">
            <label for="name" class="form-label">Name</label>
            <input type="text" id="name" class="form-control" value="${product.getName()}" readonly>
        </div>
        <div class="mb-3">
            <label for="description" class="form-label">Description</label>
            <input type="text" id="description" class="form-control" value="${product.getDescription()}" readonly>
        </div>
        <div class="mb-3">
            <label for="price" class="form-label">Price</label>
            <input type="text" id="price" class="form-control" value="${product.getPrice()}" readonly>
        </div>

        <div class="mb-3">
            <label for="quantity" class="form-label">Quantity</label>
            <input type="text" id="quantity" class="form-control" value="${product.getQuantity()}" readonly>
        </div>

        <div class="mb-3">
            <label for="img" class="form-label">Image</label>
            <input type="text" id="img" class="form-control" value="${product.getImage()}" readonly>
        </div>

        <button type="submit" class="btn btn-danger">Delete Product</button>

        <a href="${pageContext.request.contextPath}/product" class="btn btn-outline-primary">Back</a>

        <p style="color:red;">${error != null ? error : ""}</p>
    </form>
</t:layout>