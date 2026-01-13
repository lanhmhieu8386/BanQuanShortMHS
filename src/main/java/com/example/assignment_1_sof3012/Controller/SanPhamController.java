package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.*;
import com.example.assignment_1_sof3012.Service.*;
import com.example.assignment_1_sof3012.Service.ServiceImpl.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;

@WebServlet(name = "SanPhamController", value = {
        "/san-pham/hien-thi",
        "/san-pham/danh-muc",
        "/san-pham/thuoc-tinh",
        "/san-pham/thuoc-tinh/add",
        "/san-pham/thuoc-tinh/deletesoft",
        "/san-pham/add",
        "/san-pham/update",
        "/san-pham/view-update",
        "/san-pham/xoa-Mem",
        "/san-pham/search",
        "/san-pham/loc-theo-danh-muc",
        "/danh-muc/add",
        "/danh-muc/update",
        "/danh-muc/view-update",
        "/danh-muc/xoa-mem",

})
public class SanPhamController extends HttpServlet {

    private SanPhamService sanPhamService = new SanPhamServiceImpl();
    private DanhMucService danhMucService = new DanhMucServiceImpl();
    private ChatLieuService chatLieuService = new ChatLieuServiceImpl();
    private ThuongHieuService thuongHieuService = new ThuongHieuServiceImpl();
    private KichCoService kichCoService = new KichCoServiceImpl();
    private KieuDangService kieuDangService = new KieuDangServiceImpl();
    private MauSacService mauSacService = new MauSacServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/san-pham/hien-thi")) {
            this.hienThiSanPham(request, response);
        } else if (uri.contains("/san-pham/danh-muc")) {
            this.hienThiDanhMuc(request, response);
        } else if (uri.contains("/san-pham/thuoc-tinh")) {
            this.hienThiThuocTinh(request, response);
        } else if (uri.contains("/san-pham/view-update")) {
            this.viewUpdate(request, response);
        } else if (uri.contains("/san-pham/xoa-Mem")) {
            this.xoaMemSanPham(request, response);
        } else if (uri.contains("/danh-muc/view-update")) {
            this.viewUpdateDanhMuc(request, response);
        } else if (uri.contains("/danh-muc/xoa-mem")) {
            this.xoaMemDanhMuc(request, response);
        } else if (uri.contains("/san-pham/thuoc-tinh/deletesoft")) {
            this.deleteThuocTinh(request, response);
        } else if (uri.contains("/san-pham/search")) {
            this.timKiemNhieuTruong(request, response);
        } else if (uri.contains("/san-pham/loc-theo-danh-muc")) {
            this.locTheoDanhMuc(request, response);
        }
    }

    private void locTheoDanhMuc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idDanhMucStr = request.getParameter("id_danhMuc");
        List<SanPham> lstSanPham;

        if (idDanhMucStr != null && !idDanhMucStr.isBlank()) {
            int idDanhMuc = Integer.parseInt(idDanhMucStr);
            lstSanPham = sanPhamService.locTheoDanhmuc(idDanhMuc);
            request.setAttribute("selectedDanhMuc", idDanhMuc);
        } else {
            lstSanPham = sanPhamService.getAllSanPham(); // Nếu không chọn danh mục, show tất cả
            request.setAttribute("selectedDanhMuc", null);
        }

        request.setAttribute("lstSanPham", lstSanPham);
        request.setAttribute("activeTab", "san-pham");
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
        request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
    }

    private void timKiemNhieuTruong(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keysanpham");

        List<SanPham> lstNew;
        if (keyword != null) {
            lstNew = sanPhamService.searchSanPham(keyword);
        } else {
            lstNew = sanPhamService.getAllSanPham();
        }
        request.setAttribute("activeTab", "san-pham");
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
        request.setAttribute("lstSanPham", lstNew);
        request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
    }

    private void deleteThuocTinh(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String loai = request.getParameter("loai");
        Integer idThuocTinh = Integer.parseInt(request.getParameter("idThuocTinh"));

        switch (loai) {
            case "CHAT_LIEU" -> {
                chatLieuService.removeChatLieu(idThuocTinh);
                break;
            }
        }
        response.sendRedirect(request.getContextPath() + "/san-pham/thuoc-tinh?loai=" + loai);
    }


    private void xoaMemDanhMuc(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("idDanhMuc"));
        danhMucService.removeDanhMuc(id);
        response.sendRedirect("/san-pham/danh-muc");
    }

    private void viewUpdateDanhMuc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idDanhMuc = Integer.parseInt(request.getParameter("idDanhMuc"));
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
        request.setAttribute("danhMuc", danhMucService.getDanhMucById(idDanhMuc));
        request.getRequestDispatcher("/views/view-update-danh-muc.jsp").forward(request, response);
    }

    private void xoaMemSanPham(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        sanPhamService.deleteSanPham(id);
        response.sendRedirect("/san-pham/hien-thi");
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
        request.setAttribute("sanPham", sanPhamService.getSanPhamById(id));
        request.getRequestDispatcher("/views/view-update-san-pham.jsp").forward(request, response);
    }

    private void hienThiThuocTinh(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        Map<String, String> loaiThuocTinh = Map.of(
                "MAU_SAC", "Màu sắc",
                "SIZE", "Kích cỡ",
                "CHAT_LIEU", "Chất liệu",
                "THUONG_HIEU", "Thương hiệu",
                "KIEU_DANG", "Kiểu dáng"
        );

        request.setAttribute("loaiThuocTinh", loaiThuocTinh);
        request.setAttribute("activeTab", "thuoc-tinh");

        String loai = request.getParameter("loai");
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang
        String pageStr = request.getParameter("page");
        if (pageStr != null && !pageStr.isBlank()) {
            page = Integer.parseInt(pageStr);
        }

        List<?> fullList = java.util.Collections.emptyList(); // List đầy đủ chưa phân trang

        if (loai != null && !loai.isBlank()) {
            switch (loai) {
                case "MAU_SAC" -> fullList = mauSacService.getAllMauSac();
                case "SIZE" -> fullList = kichCoService.getAllKichCo();
                case "CHAT_LIEU" -> fullList = chatLieuService.getAllChatLieu();
                case "THUONG_HIEU" -> fullList = thuongHieuService.getAllThuongHieu();
                case "KIEU_DANG" -> fullList = kieuDangService.getAllKieuDang();
            }
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, fullList.size());
        List<?> pagedList = fullList.subList(start, end);

        int totalPages = (int) Math.ceil(fullList.size() * 1.0 / recordsPerPage);

        request.setAttribute("list", pagedList);
        request.setAttribute("selectedLoai", loai != null ? loai : "");
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);

        request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
    }

    private void hienThiDanhMuc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("activeTab", "danh-muc");
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
    }

    private void hienThiSanPham(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("activeTab", "san-pham");
        request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());


        List<SanPham> allSach = sanPhamService.getAllSanPham(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<SanPham> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstSanPham", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);

        request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/san-pham/add")) {
            this.themSanPham(request, response);
        } else if (uri.contains("/san-pham/update")) {
            this.updateSanPham(request, response);
        } else if (uri.contains("/danh-muc/add")) {
            this.addDanhMuc(request, response);
        } else if (uri.contains("/danh-muc/update")) {
            this.updateDanhMuc(request, response);
        } else if (uri.contains("/san-pham/thuoc-tinh/add")) {
            this.addThuocTinh(request, response);
        }
    }

    private void addThuocTinh(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String ten = request.getParameter("ten");
        String loai = request.getParameter("loai");
        if (ten == null || ten.isBlank()) {
            request.setAttribute("errorThuocTinh", "Vui lòng nhập tên thuộc tính");
            request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            return;
        }

        switch (loai) {
            case "THUONG_HIEU" -> {
                ThuongHieu thuongHieu = new ThuongHieu();
                thuongHieu.setTenThuongHieu(ten);
                thuongHieuService.addThuongHieu(thuongHieu);
            }
            case "CHAT_LIEU" -> {
                ChatLieu chatLieu = new ChatLieu();
                chatLieu.setTenChatLieu(ten);
                chatLieuService.addChatLieu(chatLieu);
            }
            case "KICH_CO" -> {
                KichCo kichCo = new KichCo();
                kichCo.setTenKichCo(ten);
                kichCoService.addKichCo(kichCo);
            }
            case "KIEU_DANG" -> {
                KieuDang kieuDang = new KieuDang();
                kieuDang.setTenKieuDang(ten);
                kieuDangService.addKieuDang(kieuDang);
            }
            case "MAU_SAC" -> {
                MauSac mauSac = new MauSac();
                mauSac.setTenMau(ten);
                mauSacService.addMauSac(mauSac);
            }
        }

        response.sendRedirect(request.getContextPath() + "/san-pham/thuoc-tinh?loai=" + loai);
    }

    private void updateDanhMuc(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String tenDanhMuc = request.getParameter("tenDanhMuc");
        Integer idDanhMuc = Integer.parseInt(request.getParameter("idDanhMuc"));

        if (tenDanhMuc == null || tenDanhMuc.isBlank()) {
            request.setAttribute("errorDanhMuc", "Vui lòng nhập tên danh mục");
            request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
            return;
        }
        DanhMuc danhMuc = danhMucService.getDanhMucById(idDanhMuc);
        danhMuc.setTenDanhMuc(tenDanhMuc);
        danhMuc.setNgayCapNhat(new Date());
        danhMucService.updateDanhmuc(danhMuc);
        response.sendRedirect("/san-pham/danh-muc");
    }

    private void addDanhMuc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        DanhMuc danhMuc = new DanhMuc();
        String tenDanhMuc = request.getParameter("tenDanhMuc");
        if (tenDanhMuc == null && tenDanhMuc.isBlank()) {
            request.setAttribute("errorDanhMuc", "Vui lòng nhập tên danh mục");
            request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
            return;
        }

        danhMuc.setTenDanhMuc(tenDanhMuc);
        danhMucService.addDanhMuc(danhMuc);
        response.sendRedirect("/san-pham/danh-muc");
    }

    private void updateSanPham(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String tenSanPham = request.getParameter("tenSanPham");
        if (tenSanPham == null || tenSanPham.isBlank()) {
            request.setAttribute("error", "Vui lòng nhập tên sản phẩm");
            request.setAttribute("activeTab", "san-pham");
            request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
            return;
        }
        Integer idSanPham = Integer.parseInt(request.getParameter("idSanPham"));
        SanPham sanPham = sanPhamService.getSanPhamById(idSanPham);

        ThuongHieu thuongHieu = new ThuongHieu();
        thuongHieu.setId(Integer.parseInt(request.getParameter("idThuongHieu")));
        DanhMuc danhMuc = new DanhMuc();
        danhMuc.setId(Integer.parseInt(request.getParameter("idDanhMuc")));
        ChatLieu chatLieu = new ChatLieu();
        chatLieu.setId(Integer.parseInt(request.getParameter("idChatLieu")));

        sanPham.setId(Integer.parseInt(request.getParameter("idSanPham")));
        sanPham.setMaSanPham(request.getParameter("maSanPham"));
        sanPham.setThuongHieu(thuongHieu);
        sanPham.setDanhMuc(danhMuc);
        sanPham.setChatLieu(chatLieu);
        sanPham.setTenSanPham(tenSanPham);
        sanPhamService.updateSanPham(sanPham);
        response.sendRedirect("/san-pham/hien-thi");
    }

    private void themSanPham(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String tenSanPham = request.getParameter("tenSanPham");
        if (tenSanPham == null || tenSanPham.isBlank()) {
            request.setAttribute("error", "Vui lòng nhập tên sản phẩm");
            request.setAttribute("activeTab", "san-pham");
            request.setAttribute("lstChatLieu", chatLieuService.getAllChatLieu());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstDanhMuc", danhMucService.getAllDanhMuc());
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.getRequestDispatcher("/views/san-pham.jsp").forward(request, response);
            return;
        }
        SanPham sanPham = new SanPham();

        ThuongHieu thuongHieu = new ThuongHieu();
        thuongHieu.setId(Integer.parseInt(request.getParameter("idThuongHieu")));
        DanhMuc danhMuc = new DanhMuc();
        danhMuc.setId(Integer.parseInt(request.getParameter("idDanhMuc")));
        ChatLieu chatLieu = new ChatLieu();
        chatLieu.setId(Integer.parseInt(request.getParameter("idChatLieu")));

        sanPham.setThuongHieu(thuongHieu);
        sanPham.setDanhMuc(danhMuc);
        sanPham.setChatLieu(chatLieu);
        sanPham.setTenSanPham(tenSanPham);
        sanPhamService.addSanPham(sanPham);
        response.sendRedirect("/san-pham/hien-thi");
    }
}