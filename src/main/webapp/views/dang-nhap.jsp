<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8"/>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Đăng nhập - MHS Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css" rel="stylesheet"/>
    <style>
        body {
            background: linear-gradient(135deg, #ffd6e8, #c8e7ff);
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            font-family: "Poppins", sans-serif;
        }

        .login-card {
            width: 420px;
            background-color: #fff;
            border-radius: 25px;
            box-shadow: 0 20px 40px rgba(0, 0, 0, 0.1);
            overflow: hidden;
            animation: popIn 0.5s ease-out;
        }

        .login-header {
            background: #fff;
            color: #ff6b81;
            text-align: center;
            padding: 25px 20px;
            font-size: 1.6rem;
            font-weight: 700;
            border-bottom: 1px solid #f1f1f1;
        }

        .login-header i {
            color: #ff6b81;
            margin-right: 8px;
        }

        .login-body {
            padding: 30px 25px;
        }

        .form-control {
            border-radius: 50px;
            padding: 12px 20px;
            border: 1px solid #ddd;
            transition: all 0.3s ease;
        }

        .form-control:focus {
            border-color: #ff6b81;
            box-shadow: 0 0 10px rgba(255, 107, 129, 0.2);
        }

        .input-group-text {
            background-color: #ff6b81;
            color: #fff;
            border-radius: 50px 0 0 50px;
            border: none;
        }

        .btn-login {
            border-radius: 50px;
            width: 100%;
            padding: 12px;
            font-weight: 600;
            background: linear-gradient(90deg, #ff9a9e, #fad0c4);
            border: none;
            color: #fff;
            font-size: 1rem;
            transition: all 0.3s ease;
        }

        .btn-login:hover {
            transform: translateY(-3px);
            box-shadow: 0 10px 25px rgba(255, 107, 129, 0.3);
        }

        .login-footer {
            text-align: center;
            padding: 15px;
            font-size: 0.95rem;
            color: #666;
        }

        .login-footer a {
            color: #ff6b81;
            font-weight: 600;
            text-decoration: none;
        }

        .login-footer a:hover {
            text-decoration: underline;
        }

        .social-login {
            margin-top: 20px;
            text-align: center;
        }

        .social-icons {
            display: flex;
            justify-content: center;
            gap: 20px;
        }

        .social-icons i {
            font-size: 1.5rem;
            padding: 10px;
            border-radius: 50%;
            color: #fff;
            width: 45px;
            height: 45px;
            display: flex;
            align-items: center;
            justify-content: center;
            transition: all 0.3s ease;
        }

        .social-icons .fa-google {
            background-color: #db4437;
        }

        .social-icons .fa-facebook-f {
            background-color: #3b5998;
        }

        .social-icons i:hover {
            transform: translateY(-3px);
            opacity: 0.9;
        }

        .alert-login {
            display: flex;
            align-items: center;
            gap: 10px;
            padding: 12px 16px;
            border-radius: 15px;
            background: linear-gradient(90deg, #ff7b81, #ff99a5);
            color: #fff;
            font-weight: 500;
            margin-bottom: 15px;
        }

        @keyframes popIn {
            0% {
                opacity: 0;
                transform: scale(0.8);
            }
            100% {
                opacity: 1;
                transform: scale(1);
            }
        }
    </style>
</head>

<body>
<div class="login-card">
    <div class="login-header"><i class="fas fa-store"></i> MHS STORE</div>

    <div class="login-body">
        <form action="/login" method="post">
            <c:if test="${not empty error}">
                <div class="alert-login" role="alert">
                    <i class="fas fa-exclamation-triangle"></i>
                    <span>${error}</span>
                </div>
            </c:if>

            <div class="mb-3">
                <div class="input-group">
                    <span class="input-group-text"><i class="fas fa-user"></i></span>
                    <input type="text" class="form-control" id="username" name="email" placeholder="Tên đăng nhập"
                           required/>
                </div>
            </div>

            <div class="mb-2">
                <div class="input-group">
                    <span class="input-group-text"><i class="fas fa-lock"></i></span>
                    <input type="password" class="form-control" id="password" name="password" placeholder="Mật khẩu"
                           required/>
                </div>
            </div>

            <div class="text-end mb-3">
                <a href="/quen-mat-khau" class="text-decoration-none" style="color: #ff6b81; font-size: 0.9rem">
                    Quên mật khẩu?
                </a>
            </div>

            <button type="submit" class="btn btn-login mt-2">Đăng nhập</button>

            <div class="social-login">
                <p class="text-muted mt-3 mb-2">Hoặc đăng nhập bằng</p>
                <div class="social-icons">
                    <i class="fab fa-google"></i>
                    <i class="fab fa-facebook-f"></i>
                </div>
            </div>
        </form>
    </div>

    <div class="login-footer">
        Chưa có tài khoản? <a href="/dang-ky">Đăng ký ngay</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
