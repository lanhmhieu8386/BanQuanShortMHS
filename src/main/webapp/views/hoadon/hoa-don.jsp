<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Quản lý Hóa đơn - Minh Hiếu Store</title>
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

        .logout-btn {
            color: #ffb3b3;
            font-weight: bold;
        }

        .logout-btn:hover {
            color: #fff;
            background: rgba(255, 0, 0, 0.2);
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

        .card h5 {
            color: #333;
        }

        .card {
            border-radius: 12px;
        }

        .form-label {
            font-weight: 600;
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


<!-- Main content -->
<div class="main-content">
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-primary mb-0">🧾 Quản lý hóa đơn</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35" height="35" alt="avatar">
        </div>
    </div>

    <!-- Tìm kiếm & lọc -->
    <div class="card p-3 mb-4">
        <form class="row g-3" action="/hoa-don/search" method="get">
            <div class="col-md-3">
                <input type="text" name="search" class="form-control" placeholder="Tìm theo nhiều trường">
            </div>
            <div class="col-md-3 text-end">
                <button class="btn btn-primary">Tìm kiếm</button>
            </div>
        </form>
    </div>
    <div class="card p-4 mb-4 shadow-sm">
        <h5 class="mb-3 fw-bold">Trạng thái</h5>
        <form class="row g-3 align-items-end" action="/hoa-don/loc-theo-trang-thai" method="get">
            <div class="col-md-4">
                <label class="form-label">Chọn trạng thái</label>
                <select class="form-select" name="trangThai">
                    <option value="">-- Tất cả --</option>
                    <option value="Hoàn thành">Hoàn thành</option>
                    <option value="Đang giao">Đang giao</option>
                    <option value="Đã thanh toán">Đã thanh toán</option>
                    <option value="Đã hủy">Đã hủy</option>
                </select>
            </div>
            <div class="col-md-2">
                <button class="btn btn-primary w-100" type="submit">Lọc</button>
            </div>
        </form>

        <hr class="my-4">

        <h5 class="mb-3 fw-bold">Lọc theo khoảng ngày</h5>
        <form class="row g-3" action="/hoa-don/loc-theo-ngay" method="get">
            <div class="col-md-3">
                <label class="form-label">Từ ngày</label>
                <input type="date" class="form-control" name="begin">
            </div>

            <div class="col-md-3">
                <label class="form-label">Đến ngày</label>
                <input type="date" class="form-control" name="end">
            </div>

            <div class="col-md-2 d-flex align-items-end">
                <button class="btn btn-success w-100" type="submit">Tìm kiếm</button>
            </div>
        </form>
    </div>


    <!-- Table hóa đơn -->
    <div class="card p-3">
        <table class="table table-hover align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Mã hóa đơn</th>
                <th>Khách hàng</th>
                <th>Tổng tiền</th>
                <th>Ngày thanh toán</th>
                <th>Kiểu bán</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${lstHoaDon}" var="hd" varStatus="i">
                <tr>
                    <td>${i.index + 1}</td>
                    <td>${hd.maDonHang}</td>
                    <td>${hd.tenNguoiNhan}</td>
                    <td>${hd.tongTien}</td>
                    <td>${hd.ngayCapNhat}</td>
                    <td>${hd.kieu}</td>
                    <td>${hd.trangThai}</td>
                    <td>
                        <a href="/hoa-don/detail?idHoaDon=${hd.id}" class="btn btn-sm btn-info">Chi tiết</a>
                        <button class="btn btn-sm btn-danger">Xóa</button>
                        <a href="/hoa-don/in-hoa-don?idHoaDon=${hd.id}"
                           class="btn btn-success btn-print">
                            In hóa đơn
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
        <div class="mt-3">
            <a href="/hoa-don/xuat-excel" class="btn btn-success btn-sm">
                <i class="bi bi-file-earmark-excel"></i> Xuất Excel
            </a>
        </div>
    </div>
</div>


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
