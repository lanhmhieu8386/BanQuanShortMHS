<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Thêm Phiếu giảm giá</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet">

    <!-- FIX: Gộp tất cả CSS vào 1 thẻ <style> -->
    <style>
        body {
            font-family: "Segoe UI", sans-serif;
            background-color: #f5f6fa;
            display: flex;
        }

        /* SIDEBAR */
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

        /* MAIN CONTENT */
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

        #khachHangSection {
            display: none;
        }
    </style>
</head>

<!-- FIX: Đưa scriptlet ra ngoài head để tránh lỗi Jasper -->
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
        <img src="/images/logo.png" alt="Logo"/>
        <div>MinhHiếu Store</div>
    </div>

    <!-- Nếu là Quản lý -->
    <% if ("Quản lý".equalsIgnoreCase(role)) { %>
    <a href="/trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>

    <% } else { %>
    <!-- Nếu là Nhân viên -->
    <a href="trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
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

<!-- MAIN -->
<div class="main-content">

    <!-- TOP BAR -->
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-warning mb-0">
            <i class="ri-add-circle-line"></i> Thêm Phiếu giảm giá
        </h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35">
        </div>
    </div>

    <!-- FORM -->
    <div class="card p-4">

        <form action="/phieu-giam-gia/update" method="post" class="row g-3">
            <input type="hidden" name="id" value="${pgg.id}">
            <!-- Mã phiếu -->
            <div class="col-md-6">
                <label class="form-label">Tên phiếu</label>
                <input type="text" name="tenGiamGia" class="form-control" value="${pgg.tenGiamGia}">
            </div>

            <!-- Phương thức giảm -->
            <div class="col-md-6">
                <label class="form-label">Kiểu giảm giá</label>
                <select name="kieuGiamGia" class="form-select" value="${pgg.kieuGiamGia}">
                    <option value="Theo phần trăm">Phần trăm (%)</option>
                    <option value="Theo giá trị">Tiền mặt (VNĐ)</option>
                </select>
            </div>

            <!-- Điều kiện giảm -->
            <div class="col-md-6">
                <label class="form-label">Giá trị đơn tối thiểu</label>
                <input type="number" name="giaTriDonHangToiThieu" class="form-control"
                       value="${pgg.giaTriDonHangToiThieu}">
            </div>

            <!-- Giá trị giảm -->
            <div class="col-md-6">
                <label class="form-label">Giá trị giảm tối đa</label>
                <input type="number" name="giaTriChietKhauToiDa" class="form-control"
                       value="${pgg.giaTriChietKhauToiDa}">
            </div>

            <div class="col-md-6">
                <label class="form-label">Giá trị chiết khấu</label>
                <input type="number" name="giaTriTrietKhau" class="form-control" value="${pgg.giaTriChietKhau}">
            </div>

            <!-- Số lượng -->
            <div class="col-md-6">
                <label class="form-label">Số lượng</label>
                <input type="number" name="soLuong" class="form-control" value="${pgg.soLuong}">
            </div>

            <!-- Ngày -->
            <div class="col-md-3">
                <label class="form-label">Ngày bắt đầu</label>
                <input type="date" name="ngayBatDau" class="form-control"
                       value="<fmt:formatDate value='${pgg.ngayBatDau}' pattern='yyyy-MM-dd'/>">
            </div>

            <div class="col-md-3">
                <label class="form-label">Ngày kết thúc</label>
                <input type="date" name="ngayKetThuc" class="form-control"
                       value="<fmt:formatDate value='${pgg.ngayKetThuc}' pattern='yyyy-MM-dd'/>">
            </div>

            <!-- Loại phiếu -->
            <div class="col-md-12">
                <label class="form-label">Loại phiếu</label>

                <div class="d-flex gap-4 mt-1">
                    <label>
                        <input type="radio" name="loaiPhieu" value="Công khai"
                               onclick="toggleKhachHang(false)"
                        ${pgg.phuongThucGiamGia == 'Công khai' ? "checked='checked'" : ""}>
                        Công khai
                    </label>
                    <label>
                        <input type="radio" name="loaiPhieu" value="Riêng tư"
                               onclick="toggleKhachHang(true)" ${pgg.phuongThucGiamGia == 'Riêng tư' ? "checked='checked'" : ""}>
                        Riêng tư
                    </label>
                </div>
            </div>

            <!-- Khách hàng -->
            <div id="khachHangSection" class="col-md-12 mt-3">
                <h6 class="fw-bold">Danh sách khách hàng (chọn khách được sử dụng)</h6>

                <table class="table table-bordered mt-2">
                    <thead class="table-light">
                    <tr>
                        <th>Chọn</th>
                        <th>Mã khách hàng</th>
                        <th>Tên khách hàng</th>
                        <th>Số điện thoại</th>
                        <th>Ngày sinh</th>
                        <th>Email</th>
                    </tr>
                    </thead>

                    <tbody>
                    <c:forEach items="${lstKhachHang}" var="kh">
                        <tr>
                            <td class="text-center">
                                <input type="checkbox" name="selectedKH" value="${kh.id}"
                                       <c:if test="${selectedKHIds.contains(kh.id)}">checked</c:if> >
                            </td>
                            <td>${kh.maKhachHang}</td>
                            <td>${kh.hoTen}</td>
                            <td>${kh.soDienThoai}</td>
                            <td><fmt:formatDate value="${kh.ngaySinh}" pattern="dd/MM/yyyy"/></td>
                            <td>${kh.email}</td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>

            <!-- BUTTON -->
            <div class="col-12 text-end mt-3">
                <a href="/phieu-giam-gia/hien-thi" class="btn btn-secondary">Quay lại</a>
                <button class="btn btn-primary px-4 ms-2" type="submit">
                    <i class="ri-save-3-line"></i> Lưu phiếu
                </button>
            </div>

        </form>

    </div>

</div>

<script>
    function toggleKhachHang(show) {
        document.getElementById("khachHangSection").style.display = show ? "block" : "none";
    }

    window.onload = function () {
        const isRiengTu = document.querySelector('input[name="loaiPhieu"][value="Riêng tư"]').checked;
        toggleKhachHang(isRiengTu);
    }
</script>

</body>
</html>
