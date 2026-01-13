package com.example.assignment_1_sof3012.Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "TrangChuController", value = {
        "/trang-chu/ban-hang",
        "/trang-chu/dot-giam-gia",
        "/trang-chu/hoa-don",
        "/trang-chu/khach-hang",
        "/trang-chu/nhan-vien",
        "/trang-chu/phieu-giam-gia",
        "/trang-chu/san-pham",
        "/trang-chu/thong-ke",
        "/trang-chu/home",
        "/trang-chu/dang-xuat",


})
public class TrangChuController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();

    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
    }


}