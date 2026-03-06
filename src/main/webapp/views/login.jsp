<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle = "SHOPPP">
    <main class="container py-4">
        <h2 class="mb-4">Login Form</h2>
        <form action="${pageContext.request.contextPath}/login" method="post" class="col-md-4">
            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" id="username" name="username" class="form-control" required>
            </div>

            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" id="password" name="password" class="form-control" required>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger text-center">
                        ${error}
                    </div>
                </c:if>
            </div>

            <button type="submit" class="btn btn-primary">Login</button>
            <div class="text-center mt-3">
                <p class="small">Don't have an account? <a href="${pageContext.request.contextPath}/register">Register</a></p>
            </div>

            <c:if test="${param.registerSuccess != null}">
                <div class="alert alert-success mt-3">
                    Registration successful! Please login.
                </div>
            </c:if>
            <p style="color:red;">
                ${loginError}
            </p>
        </form>
    
</main>
</t:layout>






