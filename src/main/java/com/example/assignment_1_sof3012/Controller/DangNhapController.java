package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.NhanVien;
import com.example.assignment_1_sof3012.Service.NhanVienService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.NhanVienServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name = "DangNhapController", value = {
        "/trang-chu",
        "/login",
})
public class DangNhapController extends HttpServlet {
    private NhanVienService nhanVienService = new NhanVienServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        HttpSession session = request.getSession(false);

        // Nếu đã login, đi thẳng trang chính
        if (uri.contains("/trang-chu")) {
            if (session != null && session.getAttribute("user") != null) {
                request.getRequestDispatcher("/views/trang-chu.jsp").forward(request, response);
            } else {
                // Lưu URL muốn tới trước khi login
                session = request.getSession();
                session.setAttribute("redirectAfterLogin", "/trang-chu");
                request.getRequestDispatcher("/views/dang-nhap.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();

        if (uri.contains("/login")) {
            this.dangNhap(request, response);
        }
    }

    private void dangNhap(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        NhanVien entity = nhanVienService.login(email, password);

        if (entity != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", entity);

            // Redirect về trang gốc nếu có
            String redirect = (String) session.getAttribute("redirectAfterLogin");
            if (redirect != null) {
                session.removeAttribute("redirectAfterLogin"); // tránh lặp lại
                response.sendRedirect(request.getContextPath() + redirect);
            } else {
                response.sendRedirect(request.getContextPath() + "/trang-chu");
            }

        } else {
            request.setAttribute("error", "Sai tài khoản hoặc mật khẩu!");
            request.getRequestDispatcher("/views/dang-nhap.jsp").forward(request, response);
        }
    }
}