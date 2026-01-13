<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Quản lý Khách hàng - MinhHieu Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet">
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f5f6fa;
            display: flex;
        }

        /* Sidebar */

        .sidebar {
            width: 250px;
            background: linear-gradient(180deg, #004aad, #007bff);
            min-height: 100vh;
            color: white;
            padding: 20px 0;
        }

        .sidebar .brand {
            text-align: center;
            font-size: 22px;
            font-weight: bold;
            margin-bottom: 30px;
        }

        .sidebar .brand img {
            width: 70px;
            height: 70px;
            margin-bottom: 8px;
            border-radius: 50%;
            box-shadow: 0 0 12px rgba(255, 255, 255, 0.5);
            transition: transform 0.3s;
        }

        .sidebar .brand img:hover {
            transform: scale(1.1);
        }

        .sidebar a {
            display: block;
            color: #e0e0e0;
            padding: 12px 25px;
            text-decoration: none;
            transition: 0.3s;
            font-weight: 500;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: rgba(255, 255, 255, 0.15);
            color: #fff;
        }

        .sidebar a i {
            margin-right: 10px;
        }

        /* Main content */

        .main-content {
            flex: 1;
            padding: 30px;
        }

        .navbar-top {
            background-color: #fff;
            border-radius: 10px;
            box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
            padding: 10px 20px;
            margin-bottom: 20px;
        }

        .logout-btn {
            color: #f87171;
            font-weight: 500;
        }

        .logout-btn:hover {
            color: #ef4444;
        }

        /* Table & form */

        .card {
            border: none;
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        }

        .form-label {
            font-weight: 500;
        }

        .search-bar input {
            border-radius: 20px;
            padding-left: 40px;
        }

        .search-bar i {
            position: absolute;
            left: 15px;
            top: 10px;
            color: gray;
        }
    </style>
</head>
<%@ page import="com.example.assignment_1_sof3012.Entity.NhanVien" %>

<%
    NhanVien user = (NhanVien) session.getAttribute("user");
    String role = (user != null && user.getVaiTro() != null)
            ? user.getVaiTro().getTenVaiTro()
            : "";

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<body>

<!-- Sidebar -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="Logo">
        <div>MinhHiếu Store</div>
    </div>

    <!-- Nếu là Quản lý -->
    <% if ("Quản lý".equalsIgnoreCase(role)) { %>


    <!-- Nếu là Nhân viên -->
    <a href="trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } else { %>
    <a href="trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/thong-ke/hien-thi"><i class="ri-bar-chart-2-line"></i> Thống kê</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class=" ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/phieu-giam-gia/hien-thi"><i class="ri-coupon-3-line"></i> Phiếu giảm giá</a>
    <a href="/dot-giam-gia/hien-thi"><i class="ri-discount-percent-line"></i> Đợt giảm giá</a>
    <a href="/nhan-vien/hien-thi"><i class="ri-user-3-line"></i> Nhân viên</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } %>

    <a href="dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>


<!-- MAIN CONTENT -->
<div class="main-content">
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-primary mb-0"><i class="ri-team-line"></i> Quản lý Khách hàng</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35" height="35" alt="avatar">
        </div>
    </div>

    <div class="card p-4 shadow-sm border-0 mb-4" style="border-radius: 12px;">
        <h4 class="mb-4 fw-bold text-primary">
            <i class="ri-user-add-line"></i> Thêm khách hàng
        </h4>

        <form action="/khach-hang/add" method="post" class="row g-4">

            <!-- Tên khách hàng -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Tên khách hàng</label>
                <input type="text" name="tenKhachHang" class="form-control" placeholder="Nhập tên"
                       value="${khachHang.hoTen}">
            </div>

            <!-- Số điện thoại -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Số điện thoại</label>
                <input type="text" name="soDienThoai" class="form-control" placeholder="Nhập số điện thoại"
                       value="${khachHang.soDienThoai}">
            </div>

            <!-- Email -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Email</label>
                <input type="email" name="email" class="form-control" placeholder="Nhập email"
                       value="${khachHang.email}">
            </div>

            <!-- Ngày sinh -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Ngày sinh</label>
                <input type="date" name="ngaySinh" class="form-control"
                       value="<fmt:formatDate value='${khachHang.ngaySinh}' pattern='yyyy-MM-dd'/>">
            </div>

            <div class="col-12 text-center mt-2">
                <button type="submit" class="btn btn-primary px-5 py-2" style="border-radius: 10px;">
                    <i class="ri-user-add-line"></i> Thêm khách hàng
                </button>
            </div>
        </form>
    </div>

    <div class="card p-4">
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h5 class="fw-bold text-secondary mb-0">📋 Danh sách khách hàng</h5>
            <div class="position-relative search-bar">
                <i class="ri-search-line"></i>
                <form action="/khach-hang/search" method="get">
                    <input type="text" name="keyword" class="form-control" placeholder="Tìm kiếm khách hàng...">
                </form>
            </div>
        </div>

        <table class="table table-hover align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Mã khách hàng</th>
                <th>Họ tên</th>
                <th>Số điện thoại</th>
                <th>Ngày sinh</th>
                <th>Số lần mua</th>
                <th>Ngày mua cuối</th>
                <th>Email</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${lstKhachHang}" var="kh" varStatus="i">
                <tr onclick="window.location='/khach-hang/detail?id=${kh.id}'" style="cursor: pointer;">
                    <td>${i.index + 1}</td>
                    <td>${kh.maKhachHang}</td>
                    <td>${kh.hoTen}</td>
                    <td>${kh.soDienThoai}</td>
                    <td><fmt:formatDate value="${kh.ngaySinh}" pattern="dd/MM/yyyy"/></td>
                    <td>${kh.soLanMua}</td>
                    <td><fmt:formatDate value="${kh.ngayMuaCuoi}" pattern="dd/MM/yyyy"/></td>
                    <td>${kh.email}</td>
                    <td>
                        <a href="/khach-hang/view-update?id=${kh.id}"
                           class="btn btn-sm btn-warning d-inline-flex align-items-center gap-1">
                            <i class="ri-edit-2-line"></i>
                            Update
                        </a>
                        <a href="/khach-hang/delete?id=${kh.id}"
                           class="btn btn-sm btn-warning d-inline-flex align-items-center gap-1">
                            <i class="ri-delete-bin-line"></i>
                            Delete
                        </a>

                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>
        <div class="mt-3">
            <a href="/khach-hang/xuat-excel" class="btn btn-success btn-sm">
                <i class="bi bi-file-earmark-excel"></i> Xuất Excel
            </a>
        </div>

    </div>
</div>

</body>

</html>