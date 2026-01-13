<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">

<head>
    <meta charset="UTF-8">
    <title>Thống kê - Minh Hiếu Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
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
            border-radius: 15px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.05);
        }

        .card-header {
            background-color: #f8f9fa;
            border-bottom: none;
            font-weight: bold;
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
    <h2 class="text-center mb-4 fw-bold text-primary">📊 Bảng Thống Kê - Minh Hiếu Store</h2>

    <!-- Thống kê tổng quan -->
    <div class="row g-4 text-center">
        <div class="col-md-3">
            <div class="card shadow-sm border-0 rounded-4 bg-primary text-white">
                <div class="card-body">
                    <h5>Tổng khách hàng</h5>
                    <h2>12</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm border-0 rounded-4 bg-success text-white">
                <div class="card-body">
                    <h5>Tổng sản phẩm</h5>
                    <h2>44</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm border-0 rounded-4 bg-warning text-dark">
                <div class="card-body">
                    <h5>Tổng hóa đơn</h5>
                    <h2>230</h2>
                </div>
            </div>
        </div>

        <div class="col-md-3">
            <div class="card shadow-sm border-0 rounded-4 bg-danger text-white">
                <div class="card-body">
                    <h5>Tổng doanh thu</h5>
                    <h2>
                        <fmt:formatNumber value="450.453.222" type="currency" currencySymbol="₫"/>
                    </h2>
                </div>
            </div>
        </div>
    </div>

    <!-- Biểu đồ -->
    <div class="row mt-5">
        <div class="col-md-8">
            <div class="card shadow-sm rounded-4">
                <div class="card-header fw-bold">Doanh thu 12 tháng gần nhất</div>
                <div class="card-body">
                    <canvas id="doanhThuChart"></canvas>
                </div>
            </div>
        </div>

        <div class="col-md-4">
            <div class="card shadow-sm rounded-4">
                <div class="card-header fw-bold">Trạng thái hóa đơn</div>
                <div class="card-body">
                    <canvas id="trangThaiChart"></canvas>
                </div>
            </div>
        </div>
    </div>

    <!-- Top sản phẩm -->
    <div class="row mt-5">
        <div class="col-md-12">
            <div class="card shadow-sm rounded-4">
                <div class="card-header fw-bold">Top 5 sản phẩm bán chạy</div>
                <div class="card-body">
                    <canvas id="topSPChart"></canvas>
                </div>
            </div>
        </div>
    </div>
</div>

<script>
    // Biểu đồ doanh thu (demo)
    new Chart(document.getElementById("doanhThuChart"), {
        type: 'line',
        data: {
            labels: ["T1", "T2", "T3", "T4", "T5", "T6", "T7", "T8", "T9", "T10", "T11", "T12"],
            datasets: [{
                label: "Doanh thu (triệu đồng)",
                data: [12, 19, 8, 25, 32, 45, 38, 41, 30, 50, 65, 70],
                borderColor: "#007bff",
                backgroundColor: "rgba(0, 123, 255, 0.2)",
                tension: 0.3,
                fill: true
            }]
        }
    });

    // Biểu đồ trạng thái hóa đơn
    new Chart(document.getElementById("trangThaiChart"), {
        type: 'doughnut',
        data: {
            labels: ["Đã thanh toán", "Đang xử lý", "Đã hủy"],
            datasets: [{
                data: [80, 15, 5],
                backgroundColor: ["#28a745", "#ffc107", "#dc3545"]
            }]
        }
    });

    // Biểu đồ top sản phẩm
    new Chart(document.getElementById("topSPChart"), {
        type: 'bar',
        data: {
            labels: ["Áo Classic", "Áo Polo", "Áo Oversize", "Áo Cổ Trụ", "Áo Slim Fit"],
            datasets: [{
                label: "Số lượng bán",
                data: [150, 120, 100, 80, 60],
                backgroundColor: "#17a2b8"
            }]
        },
        options: {
            scales: {
                y: {
                    beginAtZero: true
                }
            }
        }
    });
</script>

</body>

</html>