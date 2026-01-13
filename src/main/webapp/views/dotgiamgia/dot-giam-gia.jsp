<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Quản lý Đợt giảm giá - Minh Hiếu Store</title>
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

        /* Badge trạng thái */
        .status-badge {
            display: inline-block;
            padding: 4px 10px;
            border-radius: 12px;
            font-size: 13px;
            font-weight: 600;
            color: #fff;
        }

        /* Đang hoạt động – xanh */
        .status-badge.active {
            background-color: #28a745;
        }

        /* Sắp diễn ra – vàng */
        .status-badge.pending {
            background-color: #ff9800;
        }

        /* Đã kết thúc – đỏ */
        .status-badge.expired {
            background-color: #e53935;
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
        <h4 class="fw-bold text-danger mb-0">💸 Quản lý đợt giảm giá</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35" height="35" alt="avatar">
        </div>
    </div>

    <!-- Tìm kiếm & lọc -->
    <div class="card p-3 mb-4">
        <form class="row g-3" action="/dot-giam-gia/search" method="get">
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
        <form class="row g-3 align-items-end" action="/dot-giam-gia/loc-theo-trang-thai" method="get">
            <div class="col-md-4">
                <label class="form-label">Chọn trạng thái</label>
                <select class="form-select" name="trangThai">
                    <option value="">-- Tất cả --</option>
                    <option value="Đã kết thúc">Đã kết thúc</option>
                    <option value="Đang hoạt động">Đang hoạt động</option>
                    <option value="Sắp diễn ra">Sắp diễn ra</option>
                    <option value="Tạm dừng">Tạm dừng</option>
                </select>
            </div>
            <div class="col-md-2">
                <button class="btn btn-primary w-100" type="submit">Lọc</button>
            </div>
        </form>
    </div>

    <!-- Table đợt giảm giá -->
    <div class="card p-3">
        <table class="table table-hover align-middle">
            <thead class="table-light">
            <tr>
                <th>#</th>
                <th>Mã</th>
                <th>Tên</th>
                <th>Giá trị giảm</th>
                <th>Ngày kết thúc</th>
                <th>Mô tả</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${lstDotGiamGia}" var="dgg" varStatus="i">
                <tr>
                    <td>${i.index + 1}</td>
                    <td>${dgg.maDotGiamGia}</td>
                    <td>${dgg.tenDotGiamGia}</td>
                    <td class="text-center">
                        <c:choose>
                            <c:when test="${dgg.loaiGiamGia eq 'Theo %'}">
                                <fmt:formatNumber value="${dgg.soTienGiam}"
                                                  type="number"
                                                  maxFractionDigits="0"/>%
                            </c:when>
                            <c:otherwise>
                                <fmt:formatNumber value="${dgg.soTienGiam}"
                                                  type="number"
                                                  groupingUsed="true"
                                                  maxFractionDigits="0"/> ₫
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${dgg.ngayKetThuc}</td>
                    <td>${dgg.moTa}</td>
                    <td>
                        <c:choose>
                            <c:when test="${dgg.trangThai == 'Đang hoạt động'}">
                                <span class="status-badge active">Đang hoạt động</span>
                            </c:when>
                            <c:when test="${dgg.trangThai == 'Sắp diễn ra'}">
                                <span class="status-badge pending">Sắp diễn ra</span>
                            </c:when>
                            <c:otherwise>
                                <span class="status-badge expired">Đã kết thúc</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>
                        <a href="/dot-giam-gia/view-update?idDotGiamGia=${dgg.id}"
                           class="btn btn-sm btn-warning d-inline-flex align-items-center gap-1">
                            <i class="bi bi-pencil-square"></i>
                            Sửa
                        </a>
                        <a href="/dot-giam-gia/deletesoft?id=${dgg.id}"
                           class="btn btn-sm btn-warning d-inline-flex align-items-center gap-1">
                            <i class="bi bi-trash-fill"></i>
                            Xóa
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
            <a href="/dot-giam-gia/xuat-excel" class="btn btn-success btn-sm">
                <i class="bi bi-file-earmark-excel"></i> Xuất Excel
            </a>
        </div>
        <div class="mt-3 text-end">
            <a href="/dot-giam-gia/view-add" class="btn btn-danger">
                Thêm đợt mới
            </a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>
