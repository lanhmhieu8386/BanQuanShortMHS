<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib
        prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Quản lý Sản phẩm chi tiết - Minh Hiếu Store</title>
    <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
            rel="stylesheet"
    />
    <link
            href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css"
            rel="stylesheet"
    />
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

        body {
            font-family: "Segoe UI", sans-serif;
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

        /* Modal rộng full */
        .modal-dialog.modal-lg {
            max-width: 900px;
        }
    </style>
</head>

<%@ page import="com.example.assignment_1_sof3012.Entity.NhanVien" %>
<%
    NhanVien user = (NhanVien) session.getAttribute("user");
    String role = (user
            != null && user.getVaiTro() != null) ? user.getVaiTro().getTenVaiTro() : "";
    if (user == null) {
        response.sendRedirect(request.getContextPath() +
                "/login");
        return;
    } %>

<body>
<!-- Sidebar -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="Logo"/>
        <div>MinhHiếu Store</div>
    </div>

    <!-- Nếu là Quản lý -->
    <% if ("Quản lý".equalsIgnoreCase(role)) { %>

    <!-- Nếu là Nhân viên -->
    <a href="/trang-chu.jsp" class="active"
    ><i class="ri-home-4-line"></i> Trang chủ</a
    >
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"
    ><i class="ri-shopping-bag-3-line"></i> Bán hàng</a
    >
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } else { %>
    <a href="trang-chu.jsp" class="active"
    ><i class="ri-home-4-line"></i> Trang chủ</a
    >
    <a href="/thong-ke/hien-thi"
    ><i class="ri-bar-chart-2-line"></i> Thống kê</a
    >
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"
    ><i class="ri-shopping-bag-3-line"></i> Bán hàng</a
    >
    <a href="/phieu-giam-gia/hien-thi"
    ><i class="ri-coupon-3-line"></i> Phiếu giảm giá</a
    >
    <a href="/dot-giam-gia/hien-thi"
    ><i class="ri-discount-percent-line"></i> Đợt giảm giá</a
    >
    <a href="/nhan-vien/hien-thi"><i class="ri-user-3-line"></i> Nhân viên</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } %>

    <a href="/login" class="logout-btn"
    ><i class="ri-logout-box-line"></i> Đăng xuất</a
    >
</div>

<!-- Main content -->
<div class="main-content">
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-primary mb-0">🛍 Quản lý sản phẩm chi tiết</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img
                    src="https://i.pravatar.cc/40"
                    class="rounded-circle"
                    width="35"
                    height="35"
                    alt="avatar"
            />
        </div>
    </div>

    <div class="card shadow-sm p-4 mb-4">
        <form class="row g-3 align-items-end" action="/san-pham-chi-tiet/search" method="get">
            <!-- Hàng tìm kiếm & giá -->
            <div class="col-md-4">
                <label class="form-label">Tìm kiếm</label>
                <input type="text" class="form-control" placeholder="Tìm theo nhiều trường" name="keyword"/>
            </div>
            <div class="col-md-2">
                <label class="form-label">Giá min</label>
                <input type="number" class="form-control" name="giaMin" placeholder="0"/>
            </div>
            <div class="col-md-2">
                <label class="form-label">Giá max</label>
                <input type="number" class="form-control" name="giaMax" placeholder="0"/>
            </div>
            <div class="col-md-4 d-flex gap-2">
                <button type="submit" class="btn btn-primary flex-grow-1">Tìm kiếm</button>
                <a href="/san-pham-chi-tiet/quet-qr" class="btn btn-primary">
                    <i class="ri-scan-line"></i> QUÉT QR
                </a>
            </div>
        </form>


        <!-- Hàng combobox lọc -->
        <div class="row g-3 mt-2">

            <!-- Lọc theo sản phẩm -->
            <div class="col-md-4">
                <form action="/san-pham-chi-tiet/loc-theo-san-pham" method="get">
                    <label class="form-label fw-semibold">Sản phẩm</label>
                    <select class="form-select" name="idSanPham" onchange="this.form.submit()">
                        <option value="">-- Tất cả sản phẩm --</option>
                        <c:forEach var="sp" items="${lstSanPham}">
                            <option value="${sp.id}" ${sp.id == selectedSanPham ? 'selected' : ''}>
                                    ${sp.tenSanPham}
                            </option>
                        </c:forEach>
                    </select>
                </form>
            </div>

            <!-- Lọc theo thương hiệu -->
            <div class="col-md-4">
                <form action="/san-pham-chi-tiet/loc-theo-thuong-hieu" method="get">
                    <label class="form-label fw-semibold">Thương hiệu</label>
                    <select class="form-select" name="idThuongHieu" onchange="this.form.submit()">
                        <option value="">-- Tất cả thương hiệu --</option>
                        <c:forEach var="th" items="${lstThuongHieu}">
                            <option value="${th.id}" ${th.id == selectedThuongHieu ? 'selected' : ''}>
                                    ${th.tenThuongHieu}
                            </option>
                        </c:forEach>
                    </select>
                </form>
            </div>

            <!-- Lọc theo màu sắc -->
            <div class="col-md-4">
                <form action="/san-pham-chi-tiet/loc-theo-mau-sac" method="get">
                    <label class="form-label fw-semibold">Màu sắc</label>
                    <select class="form-select" name="idMauSac" onchange="this.form.submit()">
                        <option value="">-- Tất cả màu sắc --</option>
                        <c:forEach var="ms" items="${lstMauSac}">
                            <option value="${ms.id}" ${ms.id == selectedMauSac ? 'selected' : ''}>
                                    ${ms.tenMau}
                            </option>
                        </c:forEach>
                    </select>
                </form>
            </div>

        </div>

    </div>

    <!-- Table SPCT -->
    <div class="card p-3">
        <table class="table table-hover align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Mã sản phẩm</th>
                <th>Mã SP chi tiết</th>
                <th>Màu sắc</th>
                <th>Kích cỡ</th>
                <th>Kiểu dáng</th>
                <th>Số lượng</th>
                <th>Giá</th>
                <th>Giá sau giảm</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="spct" items="${lstSanPhamChiTiet}" varStatus="i">
                <tr ondblclick="window.location.href='/san-pham-chi-tiet/detail?idSPCT=${spct.id}&idSanPham=${spct.sanPham.id}'"
                    style="cursor: pointer;">
                    <td>${i.index + 1}</td>
                    <td>${spct.sanPham.maSanPham}</td>
                    <td>${spct.maAoChiTiet}</td>
                    <td>${spct.mauSac.tenMau}</td>
                    <td>${spct.kichCo.tenKichCo}</td>
                    <td>${spct.kieuDang.tenKieuDang}</td>
                    <td>${spct.soLuong}</td>
                    <td>${spct.gia}</td>
                    <td>${spct.giaSauGiam}</td>
                    <td>
                        <c:choose
                        ><c:when test="${spct.trangThai}">Hoạt động</c:when
                        ><c:otherwise>Ngừng</c:otherwise></c:choose
                        >
                    </td>
                    <td>
                        <a
                                href="/san-pham-chi-tiet/view-update?idSPCT=${spct.id}&idSanPham=${spct.sanPham.id}"
                                class="btn btn-sm btn-warning"
                        >Sửa</a
                        >
                        <a
                                href="/spct/xoa-Mem?id=${spct.id}"
                                class="btn btn-sm btn-danger"
                        >Xóa</a
                        >
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>

        <div class="mt-3">
            <button
                    class="btn btn-success"
                    data-bs-toggle="modal"
                    data-bs-target="#modalAddSPCT"
            >
                <i class="ri-add-line"></i> Thêm SP chi tiết
            </button>
            <a href="/san-pham-chi-tiet/xuat-excel?id=${sanPham.id}" class="btn btn-success">
                <i class="ri-file-excel-2-line"></i> Xuất Excel
            </a>
        </div>
    </div>
</div>

<!-- Modal thêm SPCT -->
<div class="modal fade" id="modalAddSPCT" tabindex="-1">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <form action="/san-pham-chi-tiet/add" method="post">
                <div class="modal-header">
                    <h5 class="modal-title fw-bold text-primary">
                        ➕ Thêm sản phẩm chi tiết
                    </h5>
                    <button
                            type="button"
                            class="btn-close"
                            data-bs-dismiss="modal"
                    ></button>
                </div>
                <div class="modal-body">
                    <div class="container-fluid">
                        <div class="row g-3">
                            <div class="col-md-4">
                                <label class="form-label">Sản phẩm</label>
                                <select name="idSanPham" class="form-select" required>
                                    <option value="">-- Chọn sản phẩm --</option>
                                    <c:forEach items="${lstSanPham}" var="sp">
                                        <option value="${sp.id}">${sp.tenSanPham}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label">Màu sắc</label>
                                <select name="idMauSac" class="form-select" required>
                                    <option value="">-- Chọn màu sắc --</option>
                                    <c:forEach items="${lstMauSac}" var="m">
                                        <option value="${m.id}">${m.tenMau}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label">Kích cỡ</label>
                                <select name="idKichCo" class="form-select" required>
                                    <option value="">-- Chọn kích cỡ --</option>
                                    <c:forEach items="${lstKichCo}" var="k">
                                        <option value="${k.id}">${k.tenKichCo}</option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <div class="row g-3 mt-2">
                            <div class="col-md-4">
                                <label class="form-label">Kiểu dáng</label>
                                <select name="idKieuDang" class="form-select" required>
                                    <option value="">-- Chọn kiểu dáng --</option>
                                    <c:forEach items="${lstKieuDang}" var="kd">
                                        <option value="${kd.id}">${kd.tenKieuDang}</option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label">Số lượng</label>
                                <input type="number" name="soLuong" class="form-control" required/>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label">Giá</label>
                                <input type="number" step="0.01" name="gia" class="form-control" required/>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-success" type="submit">
                        <i class="ri-save-3-line"></i> THÊM
                    </button>
                    <button
                            type="button"
                            class="btn btn-secondary"
                            data-bs-dismiss="modal"
                    >
                        Hủy
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
