package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.NhanVien;
import com.example.assignment_1_sof3012.Entity.TaiKhoan;
import com.example.assignment_1_sof3012.Entity.VaiTro;
import com.example.assignment_1_sof3012.Mails.SendMailTest;
import com.example.assignment_1_sof3012.Service.NhanVienService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.NhanVienServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.TaiKhoanServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.VaiTroServiceImpl;
import com.example.assignment_1_sof3012.Service.TaiKhoanService;
import com.example.assignment_1_sof3012.Service.VaiTroService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "NhanVienController", value = {
        "/nhan-vien/hien-thi",
        "/nhan-vien/add",
        "/nhan-vien/detail",
        "/nhan-vien/view-update",
        "/nhan-vien/update",
        "/nhan-vien/delete",
        "/nhan-vien/search",
        "/nhan-vien/xuat-excel",
})
public class NhanVienController extends HttpServlet {
    private NhanVienService nhanVienService = new NhanVienServiceImpl();
    private VaiTroService vaiTroService = new VaiTroServiceImpl();
    private TaiKhoanService taiKhoanService = new TaiKhoanServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/nhan-vien/hien-thi")) {
            this.hienThi(request, response);
        } else if (uri.contains("/nhan-vien/detail")) {
            this.chiTietNhanVien(request, response);
        } else if (uri.contains("/nhan-vien/view-update")) {
            this.viewUpdate(request, response);
        } else if (uri.contains("/nhan-vien/delete")) {
            this.deleteNhanVien(request, response);
        } else if (uri.contains("/nhan-vien/search")) {
            this.searchNhanVien(request, response);
        } else if (uri.contains("/nhan-vien/xuat-excel")) {
            this.xuatExcel(request, response);
        }
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<NhanVien> lstNhanVien = (List<NhanVien>) request.getSession().getAttribute("lstNhanVien");
        if (lstNhanVien == null) {
            lstNhanVien = new ArrayList<>();
        }

        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách nhân viên");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Mã nhân viên");
        header.createCell(1).setCellValue("Vai trò");
        header.createCell(2).setCellValue("Tên nhân viên");
        header.createCell(3).setCellValue("Địa chỉ");
        header.createCell(4).setCellValue("Ngày sinh");
        header.createCell(5).setCellValue("Số điện thoại");
        header.createCell(6).setCellValue("Giới tính");
        header.createCell(7).setCellValue("Căn cước công dân");
        header.createCell(8).setCellValue("Email");

// Data
        int rowIdx = 1;
        for (NhanVien hd : lstNhanVien) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(hd.getMaNhanVien());
            row.createCell(1).setCellValue(hd.getVaiTro().getTenVaiTro());
            row.createCell(2).setCellValue(hd.getTenNhanVien());
            row.createCell(3).setCellValue(hd.getDiaChi());
            row.createCell(4).setCellValue(hd.getNgaySinh().toString()); // nếu là Date thì chuyển sang String
            row.createCell(5).setCellValue(hd.getSoDienThoai());
            row.createCell(6).setCellValue(hd.getGioiTinh());
            row.createCell(7).setCellValue(hd.getCanCuocCongDan());
            row.createCell(8).setCellValue(hd.getEmail());
        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=nhan-vien.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void searchNhanVien(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String key = request.getParameter("key");
        String idVaiTroStr = request.getParameter("id_vaiTro");

        List<NhanVien> lstNew = new ArrayList<>();
        Integer idVaiTro = null;

        if (idVaiTroStr != null && !idVaiTroStr.isBlank()) {
            idVaiTro = Integer.parseInt(idVaiTroStr);
        }

        if ((key != null && !key.isBlank()) && idVaiTro != null) {
            lstNew = nhanVienService.searchNhanVien(key, idVaiTro);
        } else {
            lstNew = nhanVienService.getAllNhanVien();
        }

        request.setAttribute("lstNhanVien", lstNew);
        request.setAttribute("lstVaiTro", vaiTroService.getAllVaiTro());
        request.getSession().setAttribute("lstNhanVien", lstNew);
        request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);

    }

    private void deleteNhanVien(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        nhanVienService.deleteNhanVienById(id);
        response.sendRedirect("/nhan-vien/hien-thi");
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("nhanVien", nhanVienService.getNhanVienById(id));
        request.setAttribute("lstNhanVien", nhanVienService.getAllNhanVien());
        request.setAttribute("lstVaiTro", vaiTroService.getAllVaiTro());
        request.getRequestDispatcher("/views/nhanvien/view-update.jsp").forward(request, response);
    }

    private void chiTietNhanVien(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("nhanVien", nhanVienService.getNhanVienById(id));
        List<NhanVien> allSach = nhanVienService.getAllNhanVien(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<NhanVien> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstNhanVien", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("lstVaiTro", vaiTroService.getAllVaiTro());
        request.setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("lstNhanVien", pagedSach);
        request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {


        List<NhanVien> allSach = nhanVienService.getAllNhanVien(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<NhanVien> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstNhanVien", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("lstVaiTro", vaiTroService.getAllVaiTro());
        request.setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("lstNhanVien", pagedSach);
        request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/nhan-vien/add")) {
            this.addNhanVien(request, response);
        } else if (uri.contains("/nhan-vien/update")) {
            this.updateNhanVien(request, response);
        }
    }

    private void updateNhanVien(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String ten = request.getParameter("ten");
        String diaChi = request.getParameter("diaChi");
        String soDienThoai = request.getParameter("soDienThoai");
        String ngaySinhStr = request.getParameter("ngaySinh");
        String email = request.getParameter("email");
        String canCuocCongDan = request.getParameter("canCuocCongDan");
        String gioiTinh = request.getParameter("gioiTinh");

        Date ngaySinh = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            ngaySinh = sdf.parse(ngaySinhStr);
        } catch (Exception e) {
            request.setAttribute("errorDate", "Ngày sinh không đúng định dạng");
            request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);
            return;
        }

        NhanVien nv = new NhanVien();
        nv.setId(Integer.parseInt(request.getParameter("id")));
        nv.setTenNhanVien(ten);
        nv.setDiaChi(diaChi);
        nv.setSoDienThoai(soDienThoai);
        nv.setEmail(email);
        nv.setNgaySinh(ngaySinh);
        nv.setCanCuocCongDan(canCuocCongDan);
        nv.setGioiTinh(gioiTinh);

        VaiTro vaiTro = new VaiTro();
        vaiTro.setId(Integer.parseInt(request.getParameter("idVaiTro")));
        nv.setVaiTro(vaiTro);

        nhanVienService.updateNhanVien(nv);
        response.sendRedirect("/nhan-vien/hien-thi");

    }

    private void addNhanVien(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {


        String ten = request.getParameter("ten");
        String diaChi = request.getParameter("diaChi");
        String soDienThoai = request.getParameter("soDienThoai");
        String ngaySinhStr = request.getParameter("ngaySinh");
        String email = request.getParameter("email");
        String canCuocCongDan = request.getParameter("canCuocCongDan");
        String gioiTinh = request.getParameter("gioiTinh");


        Date ngaySinh = null;
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setLenient(false);
            ngaySinh = sdf.parse(ngaySinhStr);
        } catch (Exception e) {
            request.setAttribute("errorDate", "Ngày sinh không đúng định dạng");
            request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);
            return;
        }


        TaiKhoan tk = new TaiKhoan();
        tk.setEmail(email);
        tk.setSoDienThoai(soDienThoai);
        tk.setMatKhau("123456");
        tk.setNguoiTao("Hệ thống");

        taiKhoanService.addTaiKhoan(tk);


        NhanVien nv = new NhanVien();
        nv.setTenNhanVien(ten);
        nv.setDiaChi(diaChi);
        nv.setSoDienThoai(soDienThoai);
        nv.setEmail(email);
        nv.setNgaySinh(ngaySinh);
        nv.setCanCuocCongDan(canCuocCongDan);
        nv.setGioiTinh(gioiTinh);
        nv.setTrangThaiXoa(false);
        nv.setTrangThai(true);
        nv.setTaiKhoan(tk);

        VaiTro vaiTro = new VaiTro();
        vaiTro.setId(Integer.parseInt(request.getParameter("idVaiTro")));
        nv.setVaiTro(vaiTro);

        nhanVienService.addNhanVien(nv);

        String subject = "Thông tin tài khoản của bạn";
        String body = "<p>Xin chào " + ten + ",</p>"
                + "<p>Tài khoản nhân viên của bạn đã được tạo thành công.</p>"
                + "<hr/>"
                + "<p><b>Email đăng nhập:</b> " + email + "<br/>"
                + "<b>Mật khẩu:</b> 123456</p>"
                + "<hr/>"
                + "<p>Vui lòng đổi mật khẩu sau khi đăng nhập.</p>";

        try {
            SendMailTest.sendMail(email, subject, body);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMail", "Gửi email thất bại: " + e.getMessage());
            request.getRequestDispatcher("/views/nhanvien/nhan-vien.jsp").forward(request, response);
            return;
        }
        response.sendRedirect("/nhan-vien/hien-thi");
    }

}