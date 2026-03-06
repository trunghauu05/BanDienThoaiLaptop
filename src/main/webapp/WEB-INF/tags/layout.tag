<%@ tag body-content="scriptless" pageEncoding="UTF-8" %>
<%@ attribute name="pageTitle" required="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html> 
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>${pageTitle}</title>
        <link href="${pageContext.request.contextPath}/assets/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
        <link href="${pageContext.request.contextPath}/assets/css/style.css" rel="stylesheet">
    </head>
    <body class="d-flex flex-column min-vh-100">

        <c:choose>
            <c:when test="${pageTitle.contains('Home')}">
                <header class="hero-header" style="background-image: url('${pageContext.request.contextPath}/assets/images/banner.jpg'); min-height: 430px;">
                    <nav class="navbar navbar-expand-lg navbar-dark navbar-transparent">
                        <div class="container">
                            <a class="navbar-brand fw-bold fs-3" href="${pageContext.request.contextPath}/home">
                                <i class="fa-solid fa-microchip me-2"></i>TechHub
                            </a>
                            <div class="collapse navbar-collapse" id="navbarContent">
                                <ul class="navbar-nav me-auto">
                                    <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/home">Home</a></li>

                                    <c:if test="${sessionScope.account.role == 'Admin'}">
                                        <li class="nav-item">
                                            <a class="nav-link text-warning fw-bold" href="${pageContext.request.contextPath}/admin/product">Manage Products</a>
                                        </li>
                                    </c:if>
                                </ul>

                                <div class="d-flex align-items-center gap-3">
                                    <form class="d-flex" action="${pageContext.request.contextPath}/home">
                                        <input class="form-control me-2 rounded-pill border-0" type="search" placeholder="Search..." name="search" style="opacity: 0.8;">
                                        <button class="btn btn-light rounded-pill" type="submit"><i class="fa-solid fa-magnifying-glass"></i></button>
                                    </form>

                                    <a href="${pageContext.request.contextPath}/cart" class="text-white fs-5 position-relative">
                                        <i class="fa-solid fa-cart-shopping"></i>
                                        <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger" style="font-size: 0.6rem;">${sessionScope.cart != null ? sessionScope.cart.size() : 0}</span>
                                    </a>

                                    <c:if test="${empty sessionScope.account}"><a href="${pageContext.request.contextPath}/login" class="btn btn-primary rounded-pill px-4">Login</a></c:if>

                                    <c:if test="${not empty sessionScope.account}">
                                        <div class="dropdown">
                                            <a class="btn btn-outline-light dropdown-toggle rounded-pill border-2" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                                                Hello, ${sessionScope.account.username}
                                            </a>
                                            <ul class="dropdown-menu dropdown-menu-end">
                                                <c:if test="${sessionScope.account.role == 'Admin'}">
                                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/product">Manage Products</a></li>
                                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/order">Manage Orders</a></li>
                                                    <li><hr class="dropdown-divider"></li>
                                                    </c:if>
                                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/order">My Orders</a></li>
                                                <li>
                                                    <form action="${pageContext.request.contextPath}/logout" method="post" class="px-2 py-1">
                                                        <button class="btn btn-danger w-100 btn-sm">Logout</button>
                                                    </form>
                                                </li>
                                            </ul>
                                        </div>  
                                    </c:if>
                                </div>
                            </div>
                        </div>
                    </nav>
                </header>
            </c:when>
            <c:otherwise>
                <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm mb-4 sticky-top">
                    <div class="container">
                        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/home">
                            <i class="fa-solid fa-microchip me-2"></i>TechHub
                        </a>
                        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarContent2">
                            <span class="navbar-toggler-icon"></span>
                        </button>

                        <div class="collapse navbar-collapse" id="navbarContent2">
                            <ul class="navbar-nav me-auto">
                                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/home">Home</a></li>
                                    <c:if test="${sessionScope.account.role == 'Admin'}">
                                    <li class="nav-item"><a class="nav-link text-warning" href="${pageContext.request.contextPath}/admin/product">Admin Product</a></li>
                                    <li class="nav-item"><a class="nav-link text-warning" href="${pageContext.request.contextPath}/admin/order">Admin Order</a></li>
                                    </c:if>
                            </ul>

                            <div class="d-flex align-items-center gap-3">
                                <form class="d-flex" action="${pageContext.request.contextPath}/home">
                                    <input class="form-control me-2 rounded-pill border-0 form-control-sm" type="search" placeholder="Search..." name="search">
                                    <button class="btn btn-outline-light rounded-pill btn-sm" type="submit"><i class="fa-solid fa-magnifying-glass"></i></button>
                                </form>

                                <a href="${pageContext.request.contextPath}/cart" class="text-white fs-5 position-relative">
                                    <i class="fa-solid fa-cart-shopping"></i>
                                    <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger" style="font-size: 0.6rem;">
                                        ${sessionScope.cart != null ? sessionScope.cart.size() : 0}
                                    </span>
                                </a>

                                <c:if test="${empty sessionScope.account}">
                                    <a href="${pageContext.request.contextPath}/login" class="btn btn-primary rounded-pill px-4 btn-sm">Login</a>
                                </c:if>
                                <c:if test="${not empty sessionScope.account}">
                                    <div class="dropdown">
                                        <a class="btn btn-outline-light dropdown-toggle rounded-pill border-2 btn-sm" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                                            Hello, ${sessionScope.account.username}
                                        </a>
                                        <ul class="dropdown-menu dropdown-menu-end">
                                            <c:if test="${sessionScope.account.role == 'Admin'}">
                                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/product">Manage Products</a></li>
                                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/admin/order">Manage Orders</a></li>
                                                <li><hr class="dropdown-divider"></li>
                                                </c:if>
                                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/order">My Orders</a></li>
                                            <li>
                                                <form action="${pageContext.request.contextPath}/logout" method="post" class="px-2 py-1">
                                                    <button class="btn btn-danger w-100 btn-sm">Logout</button>
                                                </form>
                                            </li>
                                        </ul>
                                    </div>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </nav>
            </c:otherwise>
        </c:choose>

        <main class="container py-4 flex-grow-1">
            <jsp:doBody />
        </main>

        <footer class="bg-dark text-white pt-4 pb-4 mt-5">
            <div class="container text-center text-md-start">
                <div class="row text-center text-md-start">

                    <div class="col-md-3 col-lg-3 col-xl-3 mx-auto mt-3">
                        <h5 class="text-uppercase mb-4 font-weight-bold text-warning">TechHub</h5>
                        <p>
                            Chúng tôi cung cấp các giải pháp công nghệ hàng đầu. 
                            Giúp bạn quản lý công việc hiệu quả và nhanh chóng.
                        </p>
                    </div>

                    <div class="col-md-2 col-lg-2 col-xl-2 mx-auto mt-3">
                        <h5 class="text-uppercase mb-4 font-weight-bold text-warning">Sản phẩm</h5>
                        <p><a href="${pageContext.request.contextPath}/home" class="text-white" style="text-decoration: none;">Trang chủ</a></p>
                        <p><a href="${pageContext.request.contextPath}/home?categoryId=2" class="text-white" style="text-decoration: none;">Điện thoại</a></p>
                        <p><a href="${pageContext.request.contextPath}/home?categoryId=3" class="text-white" style="text-decoration: none;">Phụ Kiện</a></p>

                    </div>

                    <div class="col-md-4 col-lg-3 col-xl-3 mx-auto mt-3">
                        <h5 class="text-uppercase mb-4 font-weight-bold text-warning">Liên hệ</h5>
                        <p><i class="fas fa-home mr-3"></i> Cần Thơ, Việt Nam</p>
                        <p><i class="fas fa-envelope mr-3"></i> HauNTCE190069@gmail.com</p>
                        <p><i class="fas fa-phone mr-3"></i> +84 843798921</p>
                    </div>

                </div>

                <hr class="mb-4">

                <div class="row align-items-center">
                    <div class="col-md-7 col-lg-8">
                        <p>© 2025:
                            <a href="#" style="text-decoration: none;">
                                <strong class="text-warning">TechHub.com</strong>
                            </a>
                        </p>
                    </div>
                </div>
            </div>
        </footer>

        <script src="${pageContext.request.contextPath}/assets/js/bootstrap.bundle.min.js"></script>

    </body>
</html>