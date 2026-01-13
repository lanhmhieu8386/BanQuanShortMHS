<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Trang chủ - Minh Hiếu Store</title>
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
            margin-bottom: 30px;
        }

        .card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
            transition: all 0.3s ease;
        }

        .card:hover {
            transform: translateY(-3px);
        }

        .logout-btn {
            color: #ffb3b3;
            font-weight: bold;
        }

        .logout-btn:hover {
            color: #fff;
            background: rgba(255, 0, 0, 0.2);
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
    <a href="/trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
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

    <a href="/dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>

<!-- Main content -->
<div class="main-content">
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-primary mb-0">🏠 Trang chủ quản lý</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35" height="35" alt="avatar">
        </div>
    </div>

    <div class="container-fluid">
        <div class="row g-4">
            <div class="col-md-3">
                <div class="card text-center p-3 bg-primary text-white">
                    <h6>Sản phẩm</h6>
                    <h3 class="fw-bold">44</h3>
                    <p class="small">Đang kinh doanh</p>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card text-center p-3 bg-success text-white">
                    <h6>Khách hàng</h6>
                    <h3 class="fw-bold">20</h3>
                    <p class="small">Khách hàng thân thiết</p>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card text-center p-3 bg-warning text-dark">
                    <h6>Hóa đơn</h6>
                    <h3 class="fw-bold">57</h3>
                    <p class="small">Trong tháng</p>
                </div>
            </div>

            <div class="col-md-3">
                <div class="card text-center p-3 bg-danger text-white">
                    <h6>Doanh thu</h6>
                    <h3 class="fw-bold">
                        <fmt:formatNumber value="0" type="currency" currencySymbol="₫"/>
                    </h3>
                    <p class="small">Tháng này</p>
                </div>
            </div>
        </div>

        <div class="card mt-5 p-4">
            <h5 class="fw-bold mb-3 text-primary">🕒 Hoạt động gần đây</h5>
            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>#</th>
                    <th>Thời gian</th>
                    <th>Hành động</th>
                    <th>Nhân viên</th>
                </tr>
                </thead>
                <tbody>
                <tr>
                    <td>1</td>
                    <td>06/11/2025 - 10:20</td>
                    <td>Thêm sản phẩm mới “Áo phông oversize đen”</td>
                    <td>Nguyễn Văn A</td>
                </tr>
                <tr>
                    <td>2</td>
                    <td>06/11/2025 - 09:45</td>
                    <td>Tạo hóa đơn cho khách “Lê Minh Hiếu”</td>
                    <td>Trần Thị B</td>
                </tr>
                </tbody>
            </table>
        </div>
    </div>
</div>

</body>

</html>