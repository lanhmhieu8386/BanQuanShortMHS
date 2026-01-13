<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Quản lý Sản phẩm - Minh Hiếu Store</title>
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
        <h4 class="fw-bold text-primary mb-0">🛍 Quản lý sản phẩm</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35" height="35" alt="avatar">
        </div>
    </div>

    <!-- Tabs quản lý -->
    <ul class="nav nav-tabs mb-3">

        <li class="nav-item">
            <a class="nav-link ${activeTab == 'san-pham' ? 'active' : ''}"
               href="/san-pham/hien-thi">
                Sản phẩm
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link ${activeTab == 'danh-muc' ? 'active' : ''}"
               href="/san-pham/danh-muc">
                Danh mục
            </a>
        </li>

        <li class="nav-item">
            <a class="nav-link ${activeTab == 'thuoc-tinh' ? 'active' : ''}"
               href="/san-pham/thuoc-tinh">
                Thuộc tính
            </a>
        </li>

    </ul>

    <div class="tab-content">
        <!-- Quản lý sản phẩm -->
        <div class="tab-pane fade ${activeTab == 'san-pham' ? 'show active' : ''}" id="san-pham">
            <div class="card p-3 mb-4">
                <form class="row g-3 mb-3" action="/san-pham/search" method="get">
                    <div class="col-md-4">
                        <input type="text" name="keysanpham" class="form-control" placeholder="Tìm theo nhiều trường"
                        >
                    </div>
                    <div class="col-md-4 text-end">
                        <button class="btn btn-primary" type="submit">Tìm kiếm</button>
                    </div>
                </form>
                <form class="row g-3 mb-3" action="/san-pham/loc-theo-danh-muc" method="get">
                    <div class="col-md-4">
                        <select class="form-select" name="id_danhMuc" onchange="this.form.submit()">
                            <option value="">-- Chọn danh mục --</option>
                            <c:forEach items="${lstDanhMuc}" var="dm">
                                <option value="${dm.id}" ${dm.id == selectedDanhMuc ? 'selected' : ''}>${dm.tenDanhMuc}</option>
                            </c:forEach>
                        </select>
                    </div>
                </form>
                <table class="table table-hover align-middle">
                    <thead class="table-light">
                    <tr>
                        <th>#</th>
                        <th>Mã sản phẩm</th>
                        <th>Tên sản phẩm</th>
                        <th>Danh mục</th>
                        <th>Thương hiệu</th>
                        <th>Chất liệu</th>
                        <th>Hành động</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${lstSanPham}" var="s" varStatus="i">
                        <tr ondblclick="window.location.href='/san-pham-chi-tiet/hien-thi?idSanPham=${s.id}'"
                            style="cursor: pointer;">
                            <td>${i.index + 1}</td>
                            <td>${s.maSanPham}</td>
                            <td>${s.tenSanPham}</td>
                            <td>${s.danhMuc.tenDanhMuc}</td>
                            <td>${s.thuongHieu.tenThuongHieu}</td>
                            <td>${s.chatLieu.tenChatLieu}</td>
                            <td>
                                <a href="/san-pham/view-update?id=${s.id}" class="btn btn-sm btn-warning">Sửa</a>
                                <a href="/san-pham/xoa-Mem?id=${s.id}" class="btn btn-sm btn-danger">Xóa</a>
                            </td>

                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
                <c:if test="${totalPages > 1}">
                    <nav>
                        <ul style="display: flex; gap: 8px; list-style: none; padding: 0;">

                            <!-- Nút Previous -->
                            <c:if test="${currentPage > 1}">
                                <li>
                                    <a href="?page=${currentPage - 1}"
                                       style="padding: 6px 12px; border: 1px solid #ccc; border-radius: 4px;">
                                        &laquo;
                                    </a>
                                </li>
                            </c:if>

                            <!-- Danh sách số trang -->
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <li>
                                    <a href="?page=${i}"
                                       style="
                                               padding: 6px 12px;
                                               border: 1px solid #ccc;
                                               border-radius: 4px;
                                               text-decoration: none;
                                               background-color: ${i == currentPage ? '#007bff' : 'white'};
                                               color: ${i == currentPage ? 'white' : 'black'};
                                               ">
                                            ${i}
                                    </a>
                                </li>
                            </c:forEach>

                            <!-- Nút Next -->
                            <c:if test="${currentPage < totalPages}">
                                <li>
                                    <a href="?page=${currentPage + 1}"
                                       style="padding: 6px 12px; border: 1px solid #ccc; border-radius: 4px;">
                                        &raquo;
                                    </a>
                                </li>
                            </c:if>

                        </ul>
                    </nav>
                </c:if>
                <div class="mt-3">
                    <button class="btn btn-success" data-bs-toggle="modal" data-bs-target="#modalAddSanPham">
                        <i class="ri-add-line"></i> Thêm sản phẩm mới
                    </button>
                </div>
            </div>
        </div>

        <!-- Quản lý danh mục -->
        <div class="tab-pane fade ${activeTab == 'danh-muc' ? 'show active' : ''}" id="danh-muc">
            <div class="card p-3">
                <h5>Danh mục sản phẩm</h5>
                <form class="row g-3 mb-3" action="/danh-muc/add" method="post">
                    <div class="col-md-6">
                        <input type="text" class="form-control" name="tenDanhMuc" placeholder="Tên danh mục">
                    </div>
                    <div class="col-md-6 text-end">
                        <button class="btn btn-success" type="submit">Thêm danh mục</button>
                    </div>
                </form>
                <table class="table table-hover align-middle">
                    <thead class="table-light">
                    <tr>
                        <th>#</th>
                        <th>Mã danh mục</th>
                        <th>Tên danh mục</th>
                        <th>Hành động</th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach varStatus="i" items="${lstDanhMuc}" var="dm">
                        <tr>
                            <td>${i.index + 1}</td>
                            <td>${dm.maDanhMuc}</td>
                            <td>${dm.tenDanhMuc}</td>
                            <td>
                                <a href="/danh-muc/view-update?idDanhMuc=${dm.id}"
                                   class="btn btn-sm btn-warning">Sửa</a>
                                <a href="/danh-muc/xoa-mem?idDanhMuc=${dm.id}" class="btn btn-sm btn-danger">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- Quản lý thuộc tính -->
        <div class="tab-pane fade ${activeTab == 'thuoc-tinh' ? 'show active' : ''}" id="thuoc-tinh">
            <div class="card p-3">
                <h5>Thuộc tính sản phẩm</h5>

                <form class="row g-3 mb-3" method="post" action="/san-pham/thuoc-tinh/add">
                    <input type="hidden" name="loai" value="${selectedLoai}">

                    <div class="col-md-4">
                        <input type="text" class="form-control" name="ten" placeholder="Tên thuộc tính">
                    </div>

                    <div class="col-md-4 text-end">
                        <button class="btn btn-success">Thêm thuộc tính</button>
                    </div>
                </form>


                <!-- Form chọn loại thuộc tính -->
                <form class="row g-3 mb-3" method="get" action="/san-pham/thuoc-tinh">
                    <div class="col-md-4">
                        <select class="form-select" name="loai" onchange="this.form.submit();">
                            <option value="">Chọn loại thuộc tính</option>
                            <c:forEach var="key" items="${loaiThuocTinh.keySet()}">
                                <option value="${key}" ${selectedLoai == key ? 'selected' : ''}>
                                        ${loaiThuocTinh[key]}
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </form>


                <table class="table table-hover align-middle">
                    <thead class="table-light">
                    <tr>
                        <th>#</th>
                        <th>Mã</th>
                        <th>Tên</th>
                        <th>Hành động</th>
                    </tr>
                    </thead>

                    <tbody>
                    <c:forEach var="x" items="${list}">
                        <tr>
                            <td>${x.id}</td>

                            <!-- Cột mã -->
                            <td>
                                <c:choose>
                                    <c:when test="${selectedLoai == 'MAU_SAC'}">${x.maMau}</c:when>
                                    <c:when test="${selectedLoai == 'SIZE'}">${x.maKichCo}</c:when>
                                    <c:when test="${selectedLoai == 'CHAT_LIEU'}">${x.maChatLieu}</c:when>
                                    <c:when test="${selectedLoai == 'THUONG_HIEU'}">${x.maThuongHieu}</c:when>
                                    <c:when test="${selectedLoai == 'KIEU_DANG'}">${x.maKieuDang}</c:when>
                                </c:choose>
                            </td>

                            <!-- Cột tên -->
                            <td>
                                <c:choose>
                                    <c:when test="${selectedLoai == 'MAU_SAC'}">${x.tenMau}</c:when>
                                    <c:when test="${selectedLoai == 'SIZE'}">${x.tenKichCo}</c:when>
                                    <c:when test="${selectedLoai == 'CHAT_LIEU'}">${x.tenChatLieu}</c:when>
                                    <c:when test="${selectedLoai == 'THUONG_HIEU'}">${x.tenThuongHieu}</c:when>
                                    <c:when test="${selectedLoai == 'KIEU_DANG'}">${x.tenKieuDang}</c:when>
                                </c:choose>
                            </td>

                            <td>
                                <button class="btn btn-sm btn-warning">Sửa</button>
                                <a href="/san-pham/thuoc-tinh/deletesoft?idThuocTinh=
                                        <c:choose>
                                          <c:when test="${selectedLoai == 'MAU_SAC'}">${x.maMau}</c:when>
                                          <c:when test="${selectedLoai == 'SIZE'}">${x.maKichCo}</c:when>
                                          <c:when test="${selectedLoai == 'CHAT_LIEU'}">${x.maChatLieu}</c:when>
                                          <c:when test="${selectedLoai == 'THUONG_HIEU'}">${x.maThuongHieu}</c:when>
                                          <c:when test="${selectedLoai == 'KIEU_DANG'}">${x.maKieuDang}</c:when>
                                        </c:choose>" class="btn btn-sm btn-danger">Xóa</a>
                            </td>
                        </tr>
                    </c:forEach>

                    </tbody>
                </table>
                <c:if test="${totalPages > 1}">
                    <nav>
                        <ul style="display: flex; gap: 8px; list-style: none; padding: 0;">

                            <!-- Nút Previous -->
                            <c:if test="${currentPage > 1}">
                                <li>
                                    <a href="?page=${currentPage - 1}"
                                       style="padding: 6px 12px; border: 1px solid #ccc; border-radius: 4px;">
                                        &laquo;
                                    </a>
                                </li>
                            </c:if>

                            <!-- Danh sách số trang -->
                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <li>
                                    <a href="?page=${i}"
                                       style="
                                               padding: 6px 12px;
                                               border: 1px solid #ccc;
                                               border-radius: 4px;
                                               text-decoration: none;
                                               background-color: ${i == currentPage ? '#007bff' : 'white'};
                                               color: ${i == currentPage ? 'white' : 'black'};
                                               ">
                                            ${i}
                                    </a>
                                </li>
                            </c:forEach>

                            <!-- Nút Next -->
                            <c:if test="${currentPage < totalPages}">
                                <li>
                                    <a href="?page=${currentPage + 1}"
                                       style="padding: 6px 12px; border: 1px solid #ccc; border-radius: 4px;">
                                        &raquo;
                                    </a>
                                </li>
                            </c:if>

                        </ul>
                    </nav>
                </c:if>
            </div>
        </div>

    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<div class="modal fade" id="modalAddSanPham" tabindex="-1">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">

            <form action="/san-pham/add" method="post">

                <!-- Header -->
                <div class="modal-header">
                    <h5 class="modal-title fw-bold text-primary">➕ Thêm sản phẩm mới</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>

                <!-- Body -->
                <div class="modal-body">

                    <div class="row g-3">

                        <div class="col-md-6">
                            <label class="form-label">Tên sản phẩm</label>
                            <input name="tenSanPham" class="form-control" required>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Danh mục</label>
                            <select name="idDanhMuc" class="form-select" required>
                                <option value="">-- Chọn danh mục --</option>
                                <c:forEach items="${lstDanhMuc}" var="dm">
                                    <option value="${dm.id}">${dm.tenDanhMuc}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Thương hiệu</label>
                            <select name="idThuongHieu" class="form-select" required>
                                <option value="">-- Chọn thương hiệu --</option>
                                <c:forEach items="${lstThuongHieu}" var="t">
                                    <option value="${t.id}">${t.tenThuongHieu}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label">Chất liệu</label>
                            <select name="idChatLieu" class="form-select" required>
                                <option value="">-- Chọn chất liệu --</option>
                                <c:forEach items="${lstChatLieu}" var="c">
                                    <option value="${c.id}">${c.tenChatLieu}</option>
                                </c:forEach>
                            </select>
                        </div>

                        <div class="col-12">
                            <label class="form-label">Mô tả</label>
                            <textarea name="moTa" class="form-control" rows="3"></textarea>
                        </div>

                    </div>
                </div>

                <!-- Footer -->
                <div class="modal-footer">
                    <button class="btn btn-success" type="submit">
                        <i class="ri-save-3-line"></i> Lưu sản phẩm
                    </button>
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
                        Hủy
                    </button>
                </div>

            </form>

        </div>
    </div>
</div>


</body>

</html>
