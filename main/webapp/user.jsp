
<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản Lý User</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
      rel="stylesheet">

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</head>

<body>

<div class="container mt-4">

    <h2 class="text-center text-primary mb-4">
        QUẢN LÝ NGƯỜI DÙNG
    </h2>

    <c:if test="${not empty message}">
        <div class="alert alert-info">
            ${message}
        </div>
    </c:if>

    <ul class="nav nav-tabs">

        <li class="nav-item">
            <button class="nav-link active"
                    data-bs-toggle="tab"
                    data-bs-target="#list">
                DANH SÁCH
            </button>
        </li>

        <li class="nav-item">
            <button class="nav-link"
                    data-bs-toggle="tab"
                    data-bs-target="#edit">
                CẬP NHẬT
            </button>
        </li>

    </ul>

    <div class="tab-content border border-top-0 p-3">

        <!-- DANH SÁCH -->

        <div class="tab-pane fade show active"
             id="list">

            <table class="table table-bordered table-hover">

                <thead class="table-primary">

                <tr>
                    <th>ID</th>
                    <th>Password</th>
                    <th>Fullname</th>
                    <th>Email</th>
                    <th>Role</th>
                    <th>Action</th>
                </tr>

                </thead>

                <tbody>

                <c:forEach items="${items}" var="u">

                    <tr>

                        <td>${u.id}</td>

                        <td>${u.password}</td>

                        <td>${u.fullname}</td>

                        <td>${u.email}</td>

                        <td>

                            <c:choose>

                                <c:when test="${u.admin}">
                                    <span class="badge bg-danger">
                                        Admin
                                    </span>
                                </c:when>

                                <c:otherwise>
                                    <span class="badge bg-success">
                                        User
                                    </span>
                                </c:otherwise>

                            </c:choose>

                        </td>

                        <td>

                            <a href="${pageContext.request.contextPath}/user/edit?id=${u.id}"
                               class="btn btn-sm btn-primary">
                                Edit
                            </a>

                            <a href="${pageContext.request.contextPath}/user/delete?id=${u.id}"
                               class="btn btn-sm btn-danger"
                               onclick="return confirm('Bạn có chắc muốn xóa?')">
                                Delete
                            </a>

                        </td>

                    </tr>

                </c:forEach>

                </tbody>

            </table>

        </div>

        <!-- CẬP NHẬT -->

        <div class="tab-pane fade"
             id="edit">

            <form method="post">

                <div class="mb-3">

                    <label class="form-label">
                        Username
                    </label>

                    <input type="text"
                           class="form-control"
                           name="id"
                           value="${form.id}">

                </div>

                <div class="mb-3">

                    <label class="form-label">
                        Password
                    </label>

                    <input type="text"
                           class="form-control"
                           name="password"
                           value="${form.password}">

                </div>

                <div class="mb-3">

                    <label class="form-label">
                        Fullname
                    </label>

                    <input type="text"
                           class="form-control"
                           name="fullname"
                           value="${form.fullname}">

                </div>

                <div class="mb-3">

                    <label class="form-label">
                        Email Address
                    </label>

                    <input type="email"
                           class="form-control"
                           name="email"
                           value="${form.email}">

                </div>

                <div class="mb-3">

                    <label class="form-label">
                        Role
                    </label>

                    <br>

                    <input type="radio"
                           name="admin"
                           value="true"
                           ${form.admin?'checked':''}>
                    Admin

                    <input type="radio"
                           name="admin"
                           value="false"
                           ${!form.admin?'checked':''}>
                    User

                </div>

                <button formaction="${pageContext.request.contextPath}/user/create"
                        class="btn btn-success">
                    Create
                </button>

                <button formaction="${pageContext.request.contextPath}/user/update"
                        class="btn btn-warning">
                    Update
                </button>

                <button formaction="${pageContext.request.contextPath}/user/delete?id=${form.id}"
                        class="btn btn-danger">
                    Delete
                </button>

                <button type="reset"
                        class="btn btn-secondary">
                    Reset
                </button>

            </form>

        </div>

    </div>

</div>

</body>
</html>
