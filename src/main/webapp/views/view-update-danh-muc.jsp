<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Sửa Danh Mục</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f3f6f9;
            padding: 40px;
        }

        .update-box {
            max-width: 500px;
            margin: auto;
            background: #fff;
            padding: 30px;
            border-radius: 14px;
            box-shadow: 0 6px 25px rgba(0, 0, 0, 0.08);
            transition: 0.25s ease;
        }

        .update-box:hover {
            transform: translateY(-3px);
            box-shadow: 0 12px 35px rgba(0, 0, 0, 0.12);
        }

        .header {
            font-size: 22px;
            font-weight: 700;
            color: #0d6efd;
            margin-bottom: 20px;
            text-align: center;
        }

        .form-label {
            font-weight: 600;
        }

        .btn-save {
            font-weight: 600;
            padding: 10px 20px;
            border-radius: 10px;
        }

        .btn-save:hover {
            background: #0a58ca !important;
            transform: scale(1.03);
        }

        .btn-back {
            padding: 10px 20px;
            border-radius: 10px;
        }

        .btn-back:hover {
            transform: scale(1.03);
            background: #6c757d !important;
        }
    </style>

</head>
<body>

<div class="update-box">

    <div class="header">
        <i class="bi bi-pencil-square"></i> Sửa danh mục
    </div>

    <form action="/danh-muc/update" method="post" class="mt-3">

        <input type="hidden" name="idDanhMuc" value="${danhMuc.id}">


        <label class="form-label">Mã danh mục</label>
        <input type="text" name="maDanhMuc" class="form-control mb-3" required
               value="${danhMuc.maDanhMuc}">
        <br> <br>
        <label class="form-label">Tên danh mục</label>
        <input type="text" name="tenDanhMuc" class="form-control mb-3" required
               value="${danhMuc.tenDanhMuc}">

        <div class="d-flex justify-content-end gap-2 mt-3">
            <button class="btn btn-primary btn-save" type="submit">Lưu thay đổi</button>
            <a href="/san-pham/danh-muc" class="btn btn-secondary btn-back">Quay lại</a>
        </div>

    </form>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
