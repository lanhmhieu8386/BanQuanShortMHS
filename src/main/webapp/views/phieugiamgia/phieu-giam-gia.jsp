<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Phiếu giảm giá - MinhHiếu Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet">

    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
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

        /* MAIN */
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
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        }

        /* TABLE BEAUTIFY */
        .table td, .table th {
            vertical-align: middle !important;
        }

        .badge-status {
            padding: 6px 10px;
            border-radius: 6px;
            color: white;
            font-size: 0.78rem;
        }

        .badge-active {
            background-color: #10b981;
        }

        .badge-pending {
            background-color: #f59e0b;
        }

        .badge-expired {
            background-color: #ef4444;
        }
    </style>
</head>

<%@ page import="com.example.assignment_1_sof3012.Entity.NhanVien" %>

<%
    NhanVien user = (NhanVien) session.getAttribute("user");
    String role = (user != null && user.getVaiTro() != null) ? user.getVaiTro().getTenVaiTro() : "";

    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>

<body>

<!-- SIDEBAR -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="Logo">
        <div>MinhHiếu Store</div>
    </div>

    <% if ("Quản lý".equalsIgnoreCase(role)) { %>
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

    <a href="dang-nhap.jsp"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>

<!-- MAIN -->
<div class="main-content">

    <!-- TOP BAR -->
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-warning mb-0">
            <i class="ri-coupon-3-line"></i> Quản lý Phiếu giảm giá
        </h4>

        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35">
        </div>
    </div>

    <div class="card p-3 mb-4">
        <div class="row g-3 align-items-end">

            <!-- Form lọc theo trạng thái -->
            <div class="col-md-4">
                <form action="${pageContext.request.contextPath}/phieu-giam-gia/filterbykieu" method="get"
                      class="d-flex flex-column h-100 justify-content-end">
                    <label class="form-label mb-1">Trạng thái</label>
                    <select name="trangThai" class="form-select mb-2">
                        <option value="">-- Tất cả --</option>
                        <option value="Công khai">Công khai</option>
                        <option value="Riêng tư">Riêng tư</option>
                    </select>
                    <div class="d-flex gap-2">
                        <button type="submit" class="btn btn-warning text-white px-4">
                            <i class="ri-filter-3-line"></i> Lọc
                        </button>
                        <a href="${pageContext.request.contextPath}/phieu-giam-gia/hien-thi"
                           class="btn btn-outline-secondary px-3">
                            <i class="ri-refresh-line"></i> Làm mới
                        </a>
                    </div>
                </form>
            </div>

            <!-- Form tìm kiếm -->
            <div class="col-md-5">
                <form action="/phieu-giam-gia/search" method="get" class="d-flex flex-column h-100 justify-content-end">
                    <label class="form-label mb-1">Tìm kiếm</label>
                    <div class="position-relative mb-2">
                        <i class="ri-search-line position-absolute" style="left: 12px; top: 11px; color:#9ca3af;"></i>
                        <input type="text" name="keyword" class="form-control ps-4"
                               placeholder="Nhập thông tin cần tìm...">
                    </div>
                    <button class="btn btn-primary px-4">
                        <i class="ri-search-line"></i> Tìm
                    </button>
                </form>
            </div>

        </div>
    </div>
    <div class="d-flex justify-content-end mb-3">
        <a href="/phieu-giam-gia/view-add" class="btn btn-primary">
            <i class="bi bi-plus-circle"></i> Thêm phiếu giảm giá
        </a>
    </div>
    <!-- TABLE -->
    <div class="card p-3">
        <h5 class="fw-bold mb-3">🎟️ Danh sách Phiếu giảm giá</h5>

        <table class="table table-hover align-middle">
            <thead class="table-warning">
            <tr>
                <th>#</th>
                <th>Mã phiếu</th>
                <th>Tên phiếu</th>
                <th>Giá trị giảm</th>
                <th>Số lượng</th>
                <th>Kiểu</th>
                <th>Ngày hết hạn</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach items="${lstPhieuGiamGia}" var="p" varStatus="i">
                <tr>
                    <td class="text-center">${i.index + 1}</td>

                    <td class="fw-semibold">${p.maGiamGia}</td>

                    <td>${p.tenGiamGia}</td>

                    <td class="text-center">
                        <c:choose>
                            <c:when test="${p.kieuGiamGia == 'Theo phần trăm'}">
                                ${p.giaTriChietKhau}%
                            </c:when>
                            <c:otherwise>
                                <fmt:formatNumber value="${p.giaTriChietKhau}"
                                                  type="number"
                                                  groupingUsed="true"/> ₫
                            </c:otherwise>
                        </c:choose>
                    </td>

                    <td class="text-center">${p.soLuong}</td>
                    <td class="text-center">${p.phuongThucGiamGia}</td>

                    <td>
                        <fmt:formatDate value="${p.ngayKetThuc}" pattern="dd/MM/yyyy"/>
                    </td>

                    <td>
                        <c:set var="today" value="<%= new java.util.Date() %>"/>

                        <c:choose>
                            <c:when test="${p.ngayBatDau > today}">
                                <span class="badge-status badge-pending">Chưa bắt đầu</span>
                            </c:when>

                            <c:when test="${p.ngayBatDau <= today && p.ngayKetThuc >= today}">
                                <span class="badge-status badge-active">Còn hiệu lực</span>
                            </c:when>

                            <c:otherwise>
                                <span class="badge-status badge-expired">Hết hạn</span>
                            </c:otherwise>
                        </c:choose>
                    </td>

                    <td>
                        <a href="/phieu-giam-gia/view-update?id=${p.id}" class="btn btn-sm btn-outline-warning">
                            <i class="ri-edit-2-line"></i> Sửa
                        </a>
                        <a href="#" class="btn btn-sm btn-outline-danger ms-1">
                            <i class="ri-delete-bin-line"></i> Xóa
                        </a>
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
            <a href="/phieu-giam-gia/xuat-excel" class="btn btn-success btn-sm">
                <i class="bi bi-file-earmark-excel"></i> Xuất Excel
            </a>
        </div>
    </div>

</div>

</body>
</html>
