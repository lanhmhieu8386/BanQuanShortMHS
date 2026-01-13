<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Thêm đợt giảm giá - Minh Hiếu Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css" rel="stylesheet">

    <style>
        body {
            display: flex;
            background-color: #f5f6fa;
            font-family: 'Segoe UI', sans-serif;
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
            border-radius: 50%;
            margin-bottom: 10px;
        }

        .sidebar a {
            display: block;
            color: #e0e0e0;
            padding: 12px 25px;
            text-decoration: none;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: rgba(255, 255, 255, 0.15);
            color: #fff;
        }

        .main-content {
            flex: 1;
            padding: 30px;
        }

        .navbar-top {
            background: white;
            padding: 12px 20px;
            border-radius: 10px;
            margin-bottom: 30px;
            box-shadow: 0 2px 4px #00000010;
        }

        .card {
            border-radius: 12px;
            border: none;
        }

        th, td {
            vertical-align: middle;
        }
    </style>
</head>

<body>

<!-- ===== SIDEBAR ===== -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="logo">
        <div>MinhHiếu Store</div>
    </div>

    <a href="/trang-chu.jsp"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/phieu-giam-gia/hien-thi"><i class="ri-coupon-3-line"></i> Phiếu giảm giá</a>
    <a href="/dot-giam-gia/hien-thi" class="active"><i class="ri-discount-percent-line"></i> Đợt giảm giá</a>
    <a href="/nhan-vien/hien-thi"><i class="ri-user-3-line"></i> Nhân viên</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>

    <a href="/dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>

<!-- ===== MAIN ===== -->
<div class="main-content">

    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-danger mb-0">➕ Update đợt giảm giá mới</h4>

        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5"></i>
            <img src="https://i.pravatar.cc/40" class="rounded-circle" width="35">
        </div>
    </div>

    <!-- FORM + TABLE -->
    <form action="/dot-giam-gia/update" method="post">

        <!-- ===== FORM THÔNG TIN ===== -->
        <div class="card p-4 mb-4">
            <h5 class="fw-bold mb-3">Thông tin đợt giảm giá</h5>
            <input type="hidden" name="idDotGiamGia" value="${dotGiamGia.id}">
            <div class="mb-3">
                <label class="form-label fw-semibold">Tên đợt giảm giá</label>
                <input type="text" name="tenDotGiamGia" class="form-control" value="${dotGiamGia.tenDotGiamGia}"
                       required>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Loại giảm giá</label>
                <select name="loaiGiamGia" class="form-select" required>
                    <option value="Theo %" <c:if test="${dotGiamGia.loaiGiamGia == 'Theo %'}">selected</c:if>>Theo %
                    </option>
                    <option value="Theo số tiền"
                            <c:if test="${dotGiamGia.loaiGiamGia == 'Theo số tiền'}">selected</c:if>>Theo tiền
                    </option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Giá trị giảm</label>
                <input type="number" name="soTienGiam" class="form-control" value="${dotGiamGia.soTienGiam}" required>
            </div>

            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label fw-semibold">Ngày bắt đầu</label>
                    <input type="date" name="ngayBatDau" class="form-control"
                           value="<fmt:formatDate value='${dotGiamGia.ngayKetThuc}' pattern='yyyy-MM-dd'/>" required>
                </div>

                <div class="col-md-6 mb-3">
                    <label class="form-label fw-semibold">Ngày kết thúc</label>
                    <input type="date" name="ngayKetThuc" class="form-control"
                           value="<fmt:formatDate value='${dotGiamGia.ngayKetThuc}' pattern='yyyy-MM-dd'/>"
                           required>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Mô tả</label>
                <textarea name="moTa" rows="3" class="form-control">${dotGiamGia.moTa}</textarea>
            </div>
        </div>

        <!-- ===== TABLE SẢN PHẨM ===== -->
        <div class="card p-4">
            <h5 class="fw-bold mb-3">Chọn sản phẩm áp dụng giảm giá</h5>

            <table class="table table-hover align-middle">
                <thead class="table-light">
                <tr>
                    <th width="50">
                        <input type="checkbox" id="checkAll">
                    </th>
                    <th>Mã</th>
                    <th>Tên</th>
                    <th>Thương hiệu</th>
                    <th>Màu sắc</th>
                    <th>Kích cỡ</th>
                    <th>Kiểu dáng</th>
                    <th>Số lượng</th>
                    <th>Giá bán</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach items="${lstSPCT}" var="spct">
                    <tr>
                        <td>
                            <input type="checkbox" name="idSanPham" value="${spct.id}" class="product-checkbox"
                                   <c:if test="${selectedSPCTIds.contains(spct.id)}">checked</c:if>>
                        </td>

                        <td>${spct.maAoChiTiet}</td>
                        <td>${spct.sanPham.tenSanPham}</td>
                        <td>${spct.sanPham.thuongHieu.tenThuongHieu}</td>
                        <td>${spct.mauSac.tenMau}</td>
                        <td>${spct.kichCo.tenKichCo}</td>
                        <td>${spct.kieuDang.tenKieuDang}</td>
                        <td>${spct.soLuongTon}</td>
                        <td>
                            <fmt:formatNumber value="${spct.gia}" type="number" groupingUsed="true"/> ₫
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

        <div class="text-end mt-3">
            <a href="/dot-giam-gia/hien-thi" class="btn btn-secondary">Quay lại</a>
            <button type="submit" class="btn btn-danger">Sửa đợt giảm giá</button>
        </div>

    </form>

</div>

<script>
    const checkAll = document.getElementById("checkAll");
    const checkboxes = document.querySelectorAll(".product-checkbox");

    checkAll.addEventListener("change", function () {
        checkboxes.forEach(cb => cb.checked = checkAll.checked);
    });
</script>

</body>
</html>
