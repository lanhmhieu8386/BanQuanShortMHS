<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Update Sản phẩm - Minh Hiếu Store</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet">

    <style>
        body {
            background: #f5f7fa;
            padding: 30px;
        }

        .update-container {
            max-width: 850px;
            margin: auto;
            background: #fff;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.07);
            padding: 30px;
        }

        .header-title {
            font-size: 22px;
            font-weight: 700;
            color: #0d6efd;
        }

        .form-label {
            font-weight: 600;
        }

        .btn-success {
            padding: 8px 20px;
            font-size: 15px;
        }

        .btn-secondary {
            padding: 8px 20px;
            font-size: 15px;
        }
    </style>
</head>

<body>

<div class="update-container">

    <!-- Header -->
    <div class="d-flex justify-content-between align-items-center mb-3">
        <div class="header-title"><i class="ri-edit-line"></i> Update sản phẩm</div>
        <a href="/san-pham/hien-thi" class="btn-close"></a>
    </div>

    <!-- Form -->
    <form action="/san-pham/update" method="post" class="mt-3">

        <div class="row g-4">
            <input type="hidden" value="${sanPham.id}" name="idSanPham">
            <!-- Mã SP -->
            <div class="col-md-6">
                <label class="form-label">Mã sản phẩm</label>
                <input name="maSanPham" class="form-control" required
                       value="${sanPham.maSanPham}">
            </div>

            <!-- Tên SP -->
            <div class="col-md-6">
                <label class="form-label">Tên sản phẩm</label>
                <input name="tenSanPham" class="form-control" required
                       value="${sanPham.tenSanPham}">
            </div>

            <!-- Danh mục -->
            <div class="col-md-6">
                <label class="form-label">Danh mục</label>
                <select name="idDanhMuc" class="form-select" required>
                    <option value="">-- Chọn danh mục --</option>
                    <c:forEach var="dm" items="${lstDanhMuc}">
                        <option value="${dm.id}" <c:if test="${sanPham.danhMuc.id == dm.id}">selected</c:if>>
                                ${dm.tenDanhMuc}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- Thương hiệu -->
            <div class="col-md-6">
                <label class="form-label">Thương hiệu</label>
                <select name="idThuongHieu" class="form-select" required>
                    <option value="">-- Chọn thương hiệu --</option>
                    <c:forEach var="th" items="${lstThuongHieu}">
                        <option value="${th.id}" <c:if test="${sanPham.thuongHieu.id == th.id}">selected</c:if>>
                                ${th.tenThuongHieu}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <!-- Chất liệu -->
            <div class="col-md-6">
                <label class="form-label">Chất liệu</label>
                <select name="idChatLieu" class="form-select" required>
                    <option value="">-- Chọn chất liệu --</option>
                    <c:forEach var="cl" items="${lstChatLieu}">
                        <option value="${cl.id}" <c:if test="${sanPham.chatLieu.id == cl.id}">selected</c:if>>
                                ${cl.tenChatLieu}
                        </option>
                    </c:forEach>
                </select>
            </div>

        </div>

        <!-- Footer buttons -->
        <div class="d-flex justify-content-end gap-2 mt-4">
            <button type="submit" class="btn btn-success">
                <i class="ri-save-line"></i> Lưu sản phẩm
            </button>
            <a href="/san-pham/hien-thi" class="btn btn-secondary">Hủy</a>
        </div>

    </form>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
