<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<html lang="vi">
<head>
    <title>Update khách hàng</title>

    <!-- Bootstrap + Remix Icon (nếu chưa có) -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.1.0/fonts/remixicon.css" rel="stylesheet">

</head>
<body class="bg-light">

<div class="container py-5">
    <div class="card p-4 shadow-sm border-0" style="border-radius: 12px;">

        <h4 class="mb-4 fw-bold text-primary">
            <i class="ri-user-settings-line"></i> Cập nhật khách hàng
        </h4>

        <form action="/khach-hang/update" method="post" class="row g-4">
            <input type="hidden" name="id" value="${khachHang.id}">
            <!-- Tên khách hàng -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Tên khách hàng</label>
                <input type="text" name="tenKhachHang" class="form-control"
                       value="${khachHang.hoTen}" placeholder="Nhập tên">
            </div>

            <!-- Số điện thoại -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Số điện thoại</label>
                <input type="text" name="soDienThoai" class="form-control"
                       value="${khachHang.soDienThoai}" placeholder="Nhập số điện thoại">
            </div>

            <!-- Email -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Email</label>
                <input type="email" name="email" class="form-control"
                       value="${khachHang.email}" placeholder="Nhập email">
            </div>

            <!-- Ngày sinh -->
            <div class="col-md-6">
                <label class="form-label fw-semibold">Ngày sinh</label>
                <input type="date" name="ngaySinh" class="form-control"
                       value="<fmt:formatDate value='${khachHang.ngaySinh}' pattern='yyyy-MM-dd'/>">
            </div>

            <!-- Button -->
            <div class="col-12 text-center mt-2">
                <button type="submit" class="btn btn-primary px-5 py-2" style="border-radius: 10px;">
                    <i class="ri-save-3-line"></i> Cập nhật
                </button>
            </div>

        </form>
    </div>
</div>

</body>
</html>
