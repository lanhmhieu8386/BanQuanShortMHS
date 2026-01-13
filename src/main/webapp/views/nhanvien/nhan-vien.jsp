<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="vi">

<head>
    <title>Quản lý Nhân viên - MinhHieu Store</title>
    <meta charset="UTF-8">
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

        .card {
            border: none;
            border-radius: 10px;
        }

        .table th {
            background-color: #1abc9c !important;
            color: #fff;
        }

        .btn-success {
            background-color: #1abc9c;
            border: none;
        }

        .btn-success:hover {
            background-color: #16a085;
        }

        .form-label {
            font-weight: 600;
        }

        input, select {
            border-radius: 6px !important;
        }

        .card {
            border-radius: 12px;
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
    <a href="../trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } else { %>
    <a href="../trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/thong-ke/hien-thi"><i class="ri-bar-chart-2-line"></i> Thống kê</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class=" ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/phieu-giam-gia/hien-thi"><i class="ri-coupon-3-line"></i> Phiếu giảm giá</a>
    <a href="/dot-giam-gia/hien-thi"><i class="ri-discount-percent-line"></i> Đợt giảm giá</a>
    <a href="/nhan-vien/hien-thi"><i class="ri-user-3-line"></i> Nhân viên</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } %>

    <a href="../dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>


<!-- MAIN -->
<div class="main-content">
    <h3 class="mb-4 fw-bold text-success"><i class="bi bi-person-badge-fill"></i> Quản lý Nhân viên</h3>
    <%--   Form search--%>
    <div class="card shadow-sm p-4 mb-4">
        <form action="/nhan-vien/search" method="get" class="row g-3 align-items-end">

            <div class="col-md-6">
                <label class="form-label fw-semibold">Tìm kiếm</label>
                <input type="text" name="key" class="form-control" placeholder="Nhập thông tin cần tìm...">
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold">Chọn chức vụ</label>
                <select name="id_vaiTro" class="form-select">
                    <c:forEach var="vt" items="${lstVaiTro}">
                        <option value="${vt.id}">${vt.tenVaiTro}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="col-md-2 text-end">
                <button class="btn btn-success w-100"><i class="ri-search-line"></i> Tìm kiếm</button>
            </div>

        </form>
    </div>

    <div class="card shadow-sm p-4 mb-4">
        <form action="/nhan-vien/add" method="post" class="row g-3">

            <div class="col-md-4">
                <label class="form-label fw-semibold">Tên nhân viên</label>
                <input type="text" name="ten" class="form-control" required value="${nhanVien.tenNhanVien}">
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold">Chức vụ</label>
                <select name="idVaiTro" class="form-select">
                    <c:forEach var="vt" items="${lstVaiTro}">
                        <option value="${vt.id}"
                                <c:if test="${nhanVien.vaiTro != null && nhanVien.vaiTro.id == vt.id}">selected</c:if>
                        >${vt.tenVaiTro}</option>
                    </c:forEach>
                </select>
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold">Địa chỉ</label>
                <input type="text" name="diaChi" class="form-control" value="${nhanVien.diaChi}">
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold">Ngày sinh</label>
                <input type="date" name="ngaySinh" class="form-control" value="${nhanVien.ngaySinh}">
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold">Số điện thoại</label>
                <input type="text" name="soDienThoai" class="form-control" value="${nhanVien.soDienThoai}">
            </div>

            <div class="col-md-4">
                <label class="form-label fw-semibold d-block">Giới tính</label>
                <div class="form-check form-check-inline">
                    <input class="form-check-input" type="radio" name="gioiTinh"
                           value="Nam" ${nhanVien.gioiTinh == 'Nam' ? "checked" :""}>
                    <label class="form-check-label">Nam</label>
                </div>
                <div class="form-check form-check-inline">
                    <input class="form-check-input" type="radio" name="gioiTinh"
                           value="Nữ" ${nhanVien.gioiTinh == 'Nữ' ? "checked" :""}>
                    <label class="form-check-label">Nữ</label>
                </div>
            </div>

            <div class="col-md-6">
                <label class="form-label fw-semibold">Email</label>
                <input type="email" name="email" class="form-control" value="${nhanVien.email}">
            </div>

            <div class="col-md-6">
                <label class="form-label fw-semibold">Căn cước công dân</label>
                <input type="text" name="canCuocCongDan" class="form-control" value="${nhanVien.canCuocCongDan}">
            </div>

            <div class="col-12 text-center mt-3">
                <button type="submit" class="btn btn-success px-4"><i class="ri-add-circle-line"></i> Thêm nhân viên
                </button>
            </div>

        </form>
    </div>

    <div class="card shadow-sm p-4">
        <table class="table table-hover align-middle">
            <thead>
            <tr>
                <th>#</th>
                <th>Mã nhân viên</th>
                <th>Họ tên</th>
                <th>Chức vụ</th>
                <th>Địa chỉ</th>
                <th>Số điện thoại</th>
                <th>Giới tính</th>
                <th>Email</th>
                <th>Trạng thái</th>
                <th>Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${lstNhanVien}" var="nv" varStatus="i">
                <tr onclick="window.location='/nhan-vien/detail?id=${nv.id}'" style="cursor: pointer;">
                    <td>${i.index + 1}</td>
                    <td>${nv.maNhanVien}</td>
                    <td>${nv.tenNhanVien}</td>
                    <td>${nv.vaiTro.tenVaiTro}</td>
                    <td>${nv.diaChi}</td>
                    <td>${nv.soDienThoai}</td>
                    <td>${nv.gioiTinh}</td>
                    <td>${nv.email}</td>
                    <td>${nv.trangThai ? "Đang làm" :"Nghỉ việc"}</td>
                    <td>

                        <a href="/nhan-vien/view-update?id=${nv.id}" class="btn btn-sm btn-warning"><i
                                class="bi bi-pencil-square"></i>Sửa</a>
                        <a href="/nhan-vien/delete?id=${nv.id}" class="btn btn-sm btn-danger">
                            <i class="bi bi-trash"></i> Xóa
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
            <a href="/nhan-vien/xuat-excel" class="btn btn-success btn-sm">
                <i class="bi bi-file-earmark-excel"></i> Xuất Excel
            </a>
        </div>
    </div>
</div>

</body>

</html>