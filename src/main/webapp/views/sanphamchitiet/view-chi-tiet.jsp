<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="com.example.assignment_1_sof3012.Entity.NhanVien" %>

<%
    NhanVien user = (NhanVien) session.getAttribute("user");
    String role = (user != null && user.getVaiTro() != null) ? user.getVaiTro().getTenVaiTro() : "";
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết sản phẩm chi tiết</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet"/>

    <style>
        body {
            font-family: "Segoe UI", sans-serif;
            background-color: #f5f6fa;
            display: flex;
        }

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

        .main-content {
            flex: 1;
            padding: 30px;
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

        .qr-box {
            width: 150px;
            height: 150px;
            border: 1px solid #ddd;
            padding: 10px;
            background: white;
        }
    </style>
</head>

<body>

<!-- ========== SIDEBAR ========== -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="logo">
        <div>MinhHiếu Store</div>
    </div>

    <% if ("Quản lý".equalsIgnoreCase(role)) { %>
    <a href="/trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } else { %>
    <a href="/trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/thong-ke/hien-thi"><i class="ri-bar-chart-2-line"></i> Thống kê</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/phieu-giam-gia/hien-thi"><i class="ri-coupon-3-line"></i> Phiếu giảm giá</a>
    <a href="/dot-giam-gia/hien-thi"><i class="ri-discount-percent-line"></i> Đợt giảm giá</a>
    <a href="/nhan-vien/hien-thi"><i class="ri-user-3-line"></i> Nhân viên</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } %>

    <a href="/dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>

<!-- ========== MAIN CONTENT ========== -->
<div class="main-content">
    <div class="card p-4">
        <h4 class="fw-bold text-primary mb-3">
            <i class="ri-eye-line"></i> Chi tiết sản phẩm chi tiết
        </h4>

        <form class="row g-3">

            <div class="col-md-4">
                <label class="form-label">Sản phẩm</label>
                <select class="form-select" disabled>
                    <option>${spct.sanPham.tenSanPham}</option>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label">Màu sắc</label>
                <select class="form-select">
                    <option>${spct.mauSac.tenMau}</option>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label">Kích cỡ</label>
                <select class="form-select">
                    <option>${spct.kichCo.tenKichCo}</option>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label">Kiểu dáng</label>
                <select class="form-select">
                    <option>${spct.kieuDang.tenKieuDang}</option>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label">Số lượng</label>
                <input class="form-control" value="${spct.soLuong}">
            </div>

            <div class="col-md-4">
                <label class="form-label">Giá</label>
                <input class="form-control" value="${spct.gia}">
            </div>

            <div class="col-md-4">
                <label class="form-label">Trạng thái</label>
                <select class="form-select" disabled>
                    <option>
                        <c:choose>
                            <c:when test="${spct.trangThai}">Hoạt động</c:when>
                            <c:otherwise>Ngừng</c:otherwise>
                        </c:choose>
                    </option>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label">Mã QR</label>
                <div class="qr-box">
                    <img src="${pageContext.request.contextPath}/qrcode/${spct.maAoChiTiet}.png?ts=${System.currentTimeMillis()}"
                         class="img-fluid">
                </div>
            </div>

            <div class="col-12 mt-3">
                <a href="/san-pham-chi-tiet/hien-thi" class="btn btn-secondary">
                    <i class="ri-arrow-left-line"></i> Quay lại
                </a>
                <a href="/san-pham-chi-tiet/view-update?id=${spct.id}" class="btn btn-warning">
                    <i class="ri-pencil-line"></i> Sửa
                </a>
            </div>

        </form>
    </div>
</div>

</body>
</html>
