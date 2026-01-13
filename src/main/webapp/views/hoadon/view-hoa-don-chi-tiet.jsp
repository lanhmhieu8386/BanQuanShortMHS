<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết Hóa đơn - Minh Hiếu Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background-color: #f5f6fa;
            padding: 25px;
        }

        /* Làm container rộng hơn bình thường */
        .wide-container {
            max-width: 1500px;
            margin: 0 auto;
        }

        .card {
            border-radius: 14px;
            padding: 25px;
            border: none;
            background: #ffffff;
            box-shadow: 0 4px 15px rgba(0, 0, 0, 0.07);
        }

        h3 {
            margin-bottom: 20px;
            color: #007bff;
            font-weight: 600;
        }

        .table th {
            background-color: #eef3f8 !important;
            font-weight: 600;
        }

        .table td, .table th {
            vertical-align: middle !important;
            padding: 12px 10px;
        }

        .total-row td {
            font-weight: bold;
            font-size: 1.1rem;
            background-color: #e8f5ff !important;
        }

        .btn-back {
            border-radius: 8px;
        }

        .btn-print {
            padding: 10px 20px;
            border-radius: 8px;
            font-size: 1rem;
        }
    </style>
</head>

<body>
<div class="wide-container">

    <h3>Chi tiết Hóa đơn</h3>

    <div class="mb-3">
        <a href="/hoa-don/hien-thi" class="btn btn-secondary btn-back">← Quay lại danh sách hóa đơn</a>
    </div>

    <div class="card mb-4">
        <div class="table-responsive">
            <table class="table table-bordered table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th>#</th>
                    <th>Mã HDCT</th>
                    <th>Người bán</th>
                    <th>Khách hàng</th>
                    <th>Sản phẩm</th>
                    <th>Số lượng</th>
                    <th>Đơn giá</th>
                    <th>Số tiền giảm</th>
                    <th>Thành tiền</th>
                    <th>Địa chỉ giao</th>
                    <th>Trạng thái</th>
                </tr>
                </thead>

                <tbody>
                <c:set var="tongTien" value="0"/>
                <c:forEach var="hdct" items="${lstHoaDonChiTiet}" varStatus="i">
                    <c:set var="thanhTien" value="${hdct.donGia * hdct.soLuong - hdct.hoaDon.soTienGiamGia}"/>
                    <c:set var="tongTien" value="${tongTien + thanhTien}"/>

                    <tr>
                        <td>${i.index + 1}</td>
                        <td>${hdct.maHoaDonChiTiet}</td>
                        <td>${hdct.hoaDon.nhanVien.tenNhanVien}</td>
                        <td>${hdct.hoaDon.khachHang.hoTen}</td>
                        <td>${hdct.sanPhamChiTiet.sanPham.tenSanPham}</td>
                        <td>${hdct.soLuong}</td>
                        <td>${hdct.donGia}</td>
                        <td>${hdct.hoaDon.soTienGiamGia}</td>
                        <td>${thanhTien}</td>
                        <td>${hdct.hoaDon.diaChiGiao}</td>
                        <td>${hdct.hoaDon.trangThai}</td>
                    </tr>
                </c:forEach>

                <tr class="total-row">
                    <td colspan="8" class="text-end">Tổng cộng</td>
                    <td colspan="3">${tongTien} ₫</td>
                </tr>

                </tbody>
            </table>
        </div>
    </div>

    <div class="text-end">
        <a href="/hoa-don/in-hoa-don?idHoaDon=${lstHoaDonChiTiet[0].hoaDon.id}" class="btn btn-success btn-print">
            In hóa đơn
        </a>
    </div>

</div>
</body>
</html>
