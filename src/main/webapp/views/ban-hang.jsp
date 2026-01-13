<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <title>Bán hàng - Minh Hiếu Store</title>
    <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
            rel="stylesheet"
    />
    <link
            href="https://cdn.jsdelivr.net/npm/remixicon@4.6.0/fonts/remixicon.css"
            rel="stylesheet"
    />
    <style>
        body {
            font-family: "Segoe UI", sans-serif;
            background-color: #f5f6fa;
            display: flex;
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

        .product-table tbody tr:hover {
            background-color: #f0f8ff;
        }
    </style>
</head>
<%@ page import="com.example.assignment_1_sof3012.Entity.NhanVien" %>
<%
    NhanVien user = (NhanVien) session.getAttribute("user");
    String role = (user
            != null && user.getVaiTro() != null) ? user.getVaiTro().getTenVaiTro() : "";
    if (user == null) {
        response.sendRedirect(request.getContextPath() +
                "/login");
        return;
    } %>
<body>
<!-- Sidebar -->
<div class="sidebar">
    <div class="brand">
        <img src="/images/logo.png" alt="Logo"/>
        <div>MinhHiếu Store</div>
    </div>


    <% if ("Quản lý".equalsIgnoreCase(role)) { %>
    <a href="trang-chu.jsp" class="active"><i class="ri-home-4-line"></i> Trang chủ</a>
    <a href="/san-pham/hien-thi"><i class="ri-t-shirt-line"></i> Sản phẩm</a>
    <a href="/hoa-don/hien-thi"><i class="ri-bill-line"></i> Hóa đơn</a>
    <a href="/ban-hang/hien-thi"><i class="ri-shopping-bag-3-line"></i> Bán hàng</a>
    <a href="/khach-hang/hien-thi"><i class="ri-team-line"></i> Khách hàng</a>
    <% } else { %>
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

    <a href="dang-nhap.jsp" class="logout-btn"><i class="ri-logout-box-line"></i> Đăng xuất</a>
</div>

<!-- Main content -->
<div class="main-content">
    <div class="navbar-top d-flex justify-content-between align-items-center">
        <h4 class="fw-bold text-success mb-0">🛒 Bán hàng</h4>
        <div class="d-flex align-items-center gap-3">
            <i class="ri-notification-3-line fs-5 text-secondary"></i>
            <i class="ri-settings-3-line fs-5 text-secondary"></i>
            <img
                    src="https://i.pravatar.cc/40"
                    class="rounded-circle"
                    width="35"
                    height="35"
                    alt="avatar"
            />
        </div>
    </div>

    <!-- Tabs bán hàng -->
    <ul class="nav nav-tabs mb-3" id="saleTab" role="tablist">
        <li class="nav-item" role="presentation">
            <button
                    class="nav-link active"
                    id="pos-tab"
                    data-bs-toggle="tab"
                    data-bs-target="#pos"
                    type="button">
                Bán tại quầy
            </button>
        </li>
        <li class="nav-item" role="presentation">
            <button
                    class="nav-link"
                    id="online-tab"
                    data-bs-toggle="tab"
                    data-bs-target="#online"
                    type="button"
            >
                Bán online
            </button>
        </li>
    </ul>

    <div class="tab-content" id="saleTabContent">
        <!-- Bán tại quầy -->
        <div class="tab-pane fade show active" id="pos">
            <div class="row">
                <div class="col-md-8">
                    <div class="card shadow-sm p-3 mb-4">
                        <h5 class="mb-3 text-success">Danh sách sản phẩm</h5>
                        <input
                                type="text"
                                class="form-control mb-3"
                                placeholder="Tìm kiếm sản phẩm..."
                        />
                        <table class="table table-hover product-table">
                            <thead class="table-success">
                            <tr>
                                <th>#</th>
                                <th>Tên sản phẩm</th>
                                <th>Giá</th>
                                <th>Hành động</th>
                            </tr>
                            </thead>
                            <tbody id="pos-products">
                            <tr>
                                <td>SP001</td>
                                <td>Áo phông trắng</td>
                                <td>250,000 ₫</td>
                                <td>
                                    <button
                                            class="btn btn-sm btn-primary"
                                            onclick="addToCart('Áo phông trắng',250000)"
                                    >
                                        Thêm giỏ
                                    </button>
                                </td>
                            </tr>
                            <tr>
                                <td>SP002</td>
                                <td>Áo phông tím</td>
                                <td>270,000 ₫</td>
                                <td>
                                    <button
                                            class="btn btn-sm btn-primary"
                                            onclick="addToCart('Áo phông tím',270000)"
                                    >
                                        Thêm giỏ
                                    </button>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                        <input
                                type="text"
                                class="form-control mt-3"
                                placeholder="Quét QR sản phẩm..."
                                onkeypress="scanQR(event)"
                        />
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card shadow-sm p-3">
                        <h5 class="text-primary">Giỏ hàng</h5>
                        <table class="table" id="cart-table-pos">
                            <thead>
                            <tr>
                                <th>Tên</th>
                                <th>SL</th>
                                <th>Giá</th>
                                <th>Hành động</th>
                            </tr>
                            </thead>
                            <tbody id="cart-items-pos"></tbody>
                        </table>
                        <div class="text-end fw-bold" id="cart-total-pos">
                            Tổng: 0 ₫
                        </div>
                        <div class="text-center mt-3">
                            <button
                                    class="btn btn-success px-4"
                                    data-bs-toggle="modal"
                                    data-bs-target="#checkoutModalPos"
                            >
                                Thanh toán
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- Bán online -->
        <div class="tab-pane fade" id="online">
            <div class="row">
                <div class="col-md-8">
                    <div class="card shadow-sm p-3 mb-4">
                        <h5 class="mb-3 text-success">Danh sách sản phẩm online</h5>
                        <input
                                type="text"
                                class="form-control mb-3"
                                placeholder="Tìm kiếm sản phẩm..."
                        />
                        <table class="table table-hover product-table">
                            <thead class="table-success">
                            <tr>
                                <th>#</th>
                                <th>Tên sản phẩm</th>
                                <th>Giá</th>
                                <th>Hành động</th>
                            </tr>
                            </thead>
                            <tbody id="online-products">
                            <tr>
                                <td>SP003</td>
                                <td>Áo khoác đen</td>
                                <td>500,000 ₫</td>
                                <td>
                                    <button
                                            class="btn btn-sm btn-primary"
                                            onclick="addToCart('Áo khoác đen',500000,'online')"
                                    >
                                        Thêm giỏ
                                    </button>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <div class="col-md-4">
                    <div class="card shadow-sm p-3">
                        <h5 class="text-primary">Giỏ hàng online</h5>
                        <table class="table" id="cart-table-online">
                            <thead>
                            <tr>
                                <th>Tên</th>
                                <th>SL</th>
                                <th>Giá</th>
                                <th>Hành động</th>
                            </tr>
                            </thead>
                            <tbody id="cart-items-online"></tbody>
                        </table>
                        <div class="text-end fw-bold" id="cart-total-online">
                            Tổng: 0 ₫
                        </div>
                        <div class="text-center mt-3">
                            <button
                                    class="btn btn-success px-4"
                                    data-bs-toggle="modal"
                                    data-bs-target="#checkoutModalOnline"
                            >
                                Thanh toán
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Nút Thanh toán POS và modal sửa -->
    <div class="text-center mt-3">
        <button
                class="btn btn-success px-4"
                data-bs-toggle="modal"
                data-bs-target="#checkoutModalPos"
        >
            Thanh toán
        </button>
    </div>

    <!-- Modal Thanh toán POS -->
    <div
            class="modal fade"
            id="checkoutModalPos"
            tabindex="-1"
            aria-hidden="true"
    >
        <div class="modal-dialog modal-dialog-centered modal-lg">
            <div class="modal-content">
                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title">🧾 Thanh toán tại quầy</h5>
                    <button
                            type="button"
                            class="btn-close btn-close-white"
                            data-bs-dismiss="modal"
                    ></button>
                </div>
                <div class="modal-body">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Thông tin khách hàng</h6>
                            <input type="text" class="form-control mb-2" placeholder="Họ và tên"/>
                            <input type="text" class="form-control mb-2" placeholder="Số điện thoại"/>
                            <input type="text" class="form-control mb-2" placeholder="Địa chỉ giao hàng"/>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Thông tin hóa đơn</h6>
                            <input type="text" class="form-control mb-2" placeholder="Mã hóa đơn (tự sinh)" disabled/>
                            <input type="text" class="form-control mb-2" placeholder="Nhân viên lập"
                                   value="Nguyễn Minh Hiếu" disabled/>
                            <input type="date" class="form-control mb-2" value=""/>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Phiếu giảm giá</h6>
                            <select class="form-select" id="discountSelect" onchange="updatePayment()">
                                <option value="0">-- Không áp dụng --</option>
                                <option value="0.1">Giảm 10%</option>
                                <option value="0.2">Giảm 20%</option>
                                <option value="50000">Giảm 50.000 ₫</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Phương thức thanh toán</h6>
                            <select class="form-select" id="paymentMethod" onchange="updatePayment()">
                                <option value="cash">Tiền mặt</option>
                                <option value="bank">Chuyển khoản</option>
                                <option value="card">Thẻ</option>
                                <option value="momo">Momo</option>
                            </select>
                        </div>
                        <div class="col-12">
                            <h6 class="text-primary fw-bold">Tóm tắt thanh toán</h6>
                            <table class="table table-bordered">
                                <tbody>
                                <tr>
                                    <th>Tổng tiền hàng</th>
                                    <td id="sum-total">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Giảm giá</th>
                                    <td id="discount-total">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Phí ship</th>
                                    <td>
                                        <input type="number" id="shipFee" value="0" class="form-control form-control-sm"
                                               onchange="updatePayment()"/>
                                    </td>
                                </tr>
                                <tr class="table-success">
                                    <th>Tổng phải trả</th>
                                    <td id="grand-total" class="fw-bold text-success">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Khách đưa</th>
                                    <td>
                                        <input type="number" id="cashGiven" class="form-control form-control-sm"
                                               onchange="updatePayment()"/>
                                    </td>
                                </tr>
                                <tr>
                                    <th>Tiền thừa / thiếu</th>
                                    <td id="change-result" class="fw-bold">0 ₫</td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <div class="text-center">
                        <button class="btn btn-success px-5" onclick="confirmPayment()">Xác nhận thanh toán</button>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Modal Thanh toán Online (giống POS) -->
    <div
            class="modal fade"
            id="checkoutModalOnline"
            tabindex="-1"
            aria-hidden="true"
    >
        <div class="modal-dialog modal-dialog-centered modal-lg">
            <div class="modal-content">
                <div class="modal-header bg-success text-white">
                    <h5 class="modal-title">🧾 Thanh toán online</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <div class="row g-3">
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Thông tin khách hàng</h6>
                            <input type="text" class="form-control mb-2" placeholder="Họ và tên"/>
                            <input type="text" class="form-control mb-2" placeholder="Số điện thoại"/>
                            <input type="text" class="form-control mb-2" placeholder="Địa chỉ giao hàng"/>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Thông tin hóa đơn</h6>
                            <input type="text" class="form-control mb-2" placeholder="Mã hóa đơn (tự sinh)" disabled/>
                            <input type="text" class="form-control mb-2" placeholder="Nhân viên lập"
                                   value="Nguyễn Minh Hiếu" disabled/>
                            <input type="date" class="form-control mb-2" value=""/>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Phiếu giảm giá</h6>
                            <select class="form-select" id="discountSelectOnline" onchange="updatePayment('online')">
                                <option value="0">-- Không áp dụng --</option>
                                <option value="0.1">Giảm 10%</option>
                                <option value="0.2">Giảm 20%</option>
                                <option value="50000">Giảm 50.000 ₫</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <h6 class="text-primary fw-bold">Phương thức thanh toán</h6>
                            <select class="form-select" id="paymentMethodOnline" onchange="updatePayment('online')">
                                <option value="cash">Tiền mặt</option>
                                <option value="bank">Chuyển khoản</option>
                                <option value="card">Thẻ</option>
                                <option value="momo">Momo</option>
                            </select>
                        </div>
                        <div class="col-12">
                            <h6 class="text-primary fw-bold">Tóm tắt thanh toán</h6>
                            <table class="table table-bordered">
                                <tbody>
                                <tr>
                                    <th>Tổng tiền hàng</th>
                                    <td id="sum-total-online">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Giảm giá</th>
                                    <td id="discount-total-online">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Phí ship</th>
                                    <td>
                                        <input type="number" id="shipFeeOnline" value="0"
                                               class="form-control form-control-sm" onchange="updatePayment('online')"/>
                                    </td>
                                </tr>
                                <tr class="table-success">
                                    <th>Tổng phải trả</th>
                                    <td id="grand-total-online" class="fw-bold text-success">0 ₫</td>
                                </tr>
                                <tr>
                                    <th>Khách đưa</th>
                                    <td>
                                        <input type="number" id="cashGivenOnline" class="form-control form-control-sm"
                                               onchange="updatePayment('online')"/>
                                    </td>
                                </tr>
                                <tr>
                                    <th>Tiền thừa / thiếu</th>
                                    <td id="change-result-online" class="fw-bold">0 ₫</td>
                                </tr>
                                </tbody>
                            </table>
                        </div>
                    </div>
                    <div class="text-center">
                        <button class="btn btn-success px-5" onclick="confirmPayment('online')">Xác nhận thanh toán
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- JS updatePayment và confirmPayment cần chỉnh sửa để hỗ trợ tab online -->
    <script>
        function updatePayment(tab = "pos") {
            let cart = tab === "pos" ? cartPos : cartOnline;
            let discountSelect = document.getElementById(tab === "pos" ? "discountSelect" : "discountSelectOnline");
            let shipInput = document.getElementById(tab === "pos" ? "shipFee" : "shipFeeOnline");
            let cashInput = document.getElementById(tab === "pos" ? "cashGiven" : "cashGivenOnline");
            let sumEl = document.getElementById(tab === "pos" ? "sum-total" : "sum-total-online");
            let discountEl = document.getElementById(tab === "pos" ? "discount-total" : "discount-total-online");
            let grandEl = document.getElementById(tab === "pos" ? "grand-total" : "grand-total-online");
            let changeEl = document.getElementById(tab === "pos" ? "change-result" : "change-result-online");

            let total = cart.reduce((sum, i) => sum + i.price * i.qty, 0);
            let discount = discountSelect.value;
            let ship = parseFloat(shipInput.value) || 0;
            let cashGiven = parseFloat(cashInput.value) || 0;

            let discountValue = 0;
            if (discount < 1 && discount > 0) discountValue = total * parseFloat(discount);
            else if (discount >= 1000) discountValue = parseFloat(discount);

            let grandTotal = total - discountValue + ship;
            let change = cashGiven - grandTotal;

            sumEl.innerText = formatCurrency(total);
            discountEl.innerText = formatCurrency(discountValue);
            grandEl.innerText = formatCurrency(grandTotal);
            changeEl.innerText = (change >= 0 ? "+ " : "- ") + formatCurrency(Math.abs(change));
            changeEl.style.color = change >= 0 ? "green" : "red";
        }

        function confirmPayment(tab = "pos") {
            alert("✅ Thanh toán thành công!");
            if (tab === "pos") cartPos = [];
            else cartOnline = [];
            updateCart(tab);
            let modal = bootstrap.Modal.getInstance(document.getElementById(tab === "pos" ? "checkoutModalPos" : "checkoutModalOnline"));
            modal.hide();
        }
    </script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        let cartPos = [];
        let cartOnline = [];

        function formatCurrency(n) {
            return n.toLocaleString("vi-VN", {
                style: "currency",
                currency: "VND",
            });
        }

        function updateCart(tab) {
            let cart, tableId, totalId;
            if (tab === "pos") {
                cart = cartPos;
                tableId = "cart-items-pos";
                totalId = "cart-total-pos";
            } else {
                cart = cartOnline;
                tableId = "cart-items-online";
                totalId = "cart-total-online";
            }
            let tbody = document.getElementById(tableId);
            tbody.innerHTML = "";
            let total = 0;
            cart.forEach((item, index) => {
                total += item.price * item.qty;
                tbody.innerHTML += `<tr>
                    <td>${item.name}</td>
                    <td><input type="number" value="${
                      item.qty
                    }" min="1" style="width:60px" onchange="changeQty('${tab}',${index},this.value)"></td>
                    <td>${formatCurrency(item.price * item.qty)}</td>
                    <td><button class="btn btn-sm btn-danger" onclick="removeItem('${tab}',${index})">Xóa</button></td>
                </tr>`;
            });
            document.getElementById(totalId).innerText =
                "Tổng: " + formatCurrency(total);
            if (tab === "pos")
                document.getElementById("checkout-total-pos-modal").innerText =
                    "Tổng: " + formatCurrency(total);
            else
                document.getElementById("checkout-total-online-modal").innerText =
                    "Tổng: " + formatCurrency(total);
        }

        function addToCart(name, price, tab = "pos") {
            let cart = tab === "pos" ? cartPos : cartOnline;
            let index = cart.findIndex((i) => i.name === name);
            if (index > -1) cart[index].qty++;
            else
                cart.push({
                    name: name,
                    price: price,
                    qty: 1,
                });
            updateCart(tab);
        }

        function removeItem(tab, index) {
            if (tab === "pos") cartPos.splice(index, 1);
            else cartOnline.splice(index, 1);
            updateCart(tab);
        }

        function changeQty(tab, index, value) {
            let qty = parseInt(value);
            if (qty < 1) qty = 1;
            if (tab === "pos") cartPos[index].qty = qty;
            else cartOnline[index].qty = qty;
            updateCart(tab);
        }

        function scanQR(event) {
            if (event.key === "Enter") {
                let code = event.target.value.trim();
                if (code === "QR001") addToCart("Áo phông trắng", 250000, "pos");
                else if (code === "QR002") addToCart("Áo phông tím", 270000, "pos");
                event.target.value = "";
            }
        }
    </script>
</body>
</html>
