<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="t" tagdir="/WEB-INF/tags" %>

<t:layout pageTitle="Register - TechHub">
    <div class="row justify-content-center">
        <div class="col-md-6 col-lg-5">
            <div class="card shadow-lg border-0 rounded-lg mt-4">
                <div class="card-header bg-success text-white">
                    <h3 class="text-center font-weight-light my-2">Create Account</h3>
                </div>
                <div class="card-body">
                    <form action="${pageContext.request.contextPath}/register" method="post">

                        <div class="form-floating mb-3">
                            <input class="form-control" id="fullname" type="text" name="fullname" placeholder="John Doe" value="${fullname}" required />
                            <label for="fullname">Full Name</label>
                        </div>

                        <div class="form-floating mb-3">
                            <input class="form-control" id="email" type="email" name="email" placeholder="name@example.com" value="${email}" required />
                            <label for="email">Email Address</label>
                        </div>

                        <div class="form-floating mb-3">
                            <input class="form-control" id="username" type="text" name="username" placeholder="username" value="${username}" required />
                            <label for="username">Username</label>
                        </div>

                        <div class="row mb-3">
                            <div class="col-md-6">
                                <div class="form-floating mb-3 mb-md-0">
                                    <input class="form-control" id="password" type="password" name="password" placeholder="Create a password" required />
                                    <label for="password">Password</label>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="form-floating mb-3 mb-md-0">
                                    <input class="form-control" id="confirmPass" type="password" name="confirmPass" placeholder="Confirm password" required />
                                    <label for="confirmPass">Confirm Password</label>
                                </div>
                            </div>
                        </div>

                        <p class="text-danger text-center fw-bold">${error}</p>

                        <div class="d-grid mt-4 mb-0">
                            <button type="submit" class="btn btn-success btn-block">Create Account</button>
                        </div>
                    </form>
                </div>
                <div class="card-footer text-center py-3">
                    <div class="small">
                        <a href="${pageContext.request.contextPath}/login">Have an account? Go to login</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</t:layout>