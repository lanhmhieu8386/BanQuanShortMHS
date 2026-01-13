<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update nhân viên</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Optional: Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background: #f4f7fa;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        .card {
            border-radius: 1rem;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
            background: #ffffff;
        }

        .form-label {
            color: #495057;
        }

        .btn-success {
            background: linear-gradient(135deg, #28a745, #218838);
            border: none;
        }

        .btn-success:hover {
            background: linear-gradient(135deg, #218838, #1e7e34);
        }

        .form-control:focus {
            border-color: #28a745;
            box-shadow: 0 0 0 0.2rem rgba(40, 167, 69, .25);
        }

        .form-check-input:checked {
            background-color: #28a745;
            border-color: #28a745;
        }

        h2 {
            font-weight: 700;
            margin-bottom: 1.5rem;
            color: #212529;
        }

        .card-header-custom {
            background: #28a745;
            color: #fff;
            font-weight: 600;
            font-size: 1.25rem;
            border-radius: 1rem 1rem 0 0;
            padding: 1rem 1.5rem;
            text-align: center;
        }
    </style>
</head>
<body>

<div class="container my-5">
    <div class="card mx-auto" style="max-width: 900px;">
        <div class="card-header-custom">
            Cập nhật nhân viên
        </div>
        <div class="card-body p-4">
            <form action="/nhan-vien/update" method="post" class="row g-4">
                <input type="hidden" name="id" value="${nhanVien.id}">
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Tên nhân viên</label>
                    <input type="text" name="ten" class="form-control" required value="${nhanVien.tenNhanVien}">
                </div>

                <div class="col-md-6">
                    <label class="form-label fw-semibold">Chức vụ</label>
                    <select name="idVaiTro" class="form-select">
                        <c:forEach var="vt" items="${lstVaiTro}">
                            <option value="${vt.id}"
                                    <c:if test="${nhanVien.vaiTro != null && nhanVien.vaiTro.id == vt.id}">selected</c:if>
                            >${vt.tenVaiTro}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-6">
                    <label class="form-label fw-semibold">Địa chỉ</label>
                    <input type="text" name="diaChi" class="form-control" value="${nhanVien.diaChi}">
                </div>

                <div class="col-md-6">
                    <label class="form-label fw-semibold">Ngày sinh</label>
                    <input type="date" name="ngaySinh" class="form-control" value="${nhanVien.ngaySinh}">
                </div>

                <div class="col-md-6">
                    <label class="form-label fw-semibold">Số điện thoại</label>
                    <input type="text" name="soDienThoai" class="form-control" value="${nhanVien.soDienThoai}">
                </div>

                <div class="col-md-6">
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

                <div class="col-12 text-center mt-4">
                    <button type="submit" class="btn btn-success px-5 py-2"><i class="bi bi-pencil-square"></i> Cập nhật
                    </button>
                </div>

            </form>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
