package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Mails.SendMailTest;
import com.example.assignment_1_sof3012.Service.KhachHangService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.KhachHangServiceImpl;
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

@WebServlet(name = "KhachHangController", value = {
        "/khach-hang/hien-thi",
        "/khach-hang/add",
        "/khach-hang/detail",
        "/khach-hang/view-update",
        "/khach-hang/update",
        "/khach-hang/search",
        "/khach-hang/delete",
        "/khach-hang/xuat-excel",
})
public class KhachHangController extends HttpServlet {
    private KhachHangService khachHangService = new KhachHangServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/khach-hang/hien-thi")) {
            this.hienThi(request, response);
        } else if (uri.contains("/khach-hang/detail")) {
            this.deTailKhachHang(request, response);
        } else if (uri.contains("/khach-hang/view-update")) {
            this.viewUpdateKhachHang(request, response);
        } else if (uri.contains("/khach-hang/delete")) {
            this.deleteKhachHang(request, response);
        } else if (uri.contains("/khach-hang/search")) {
            this.searchKhachHang(request, response);
        } else if (uri.contains("/khach-hang/xuat-excel")) {
            this.xuatExcel(request, response);
        }
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<KhachHang> lstKhachHang = (List<KhachHang>) request.getSession().getAttribute("lstKhachHang");
        if (lstKhachHang == null) {
            lstKhachHang = new ArrayList<>();
        }

        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách hóa đơn");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Mã khách hàng");
        header.createCell(2).setCellValue("Tên khách hàng");
        header.createCell(3).setCellValue("Số điện thoại");
        header.createCell(4).setCellValue("Email");
        header.createCell(5).setCellValue("Ngày sinh");
        header.createCell(6).setCellValue("Ngày tạo");

// Data
        int rowIdx = 1;
        for (KhachHang hd : lstKhachHang) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(hd.getId());
            row.createCell(1).setCellValue(hd.getMaKhachHang());  // Mã khách hàng
            row.createCell(2).setCellValue(hd.getHoTen());         // Tên khách hàng
            row.createCell(3).setCellValue(hd.getSoDienThoai());   // SĐT
            row.createCell(4).setCellValue(hd.getEmail());         // Email
            row.createCell(5).setCellValue(hd.getNgaySinh().toString()); // Ngày sinh
            row.createCell(6).setCellValue(hd.getNgayTao().toString());  // Ngày tạo
            // Tổng tiền
        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=khach-hang.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void searchKhachHang(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<KhachHang> lstNew;
        if (keyword != null && !keyword.isBlank()) {
            lstNew = khachHangService.searchKhachHang(keyword);
        } else {
            lstNew = khachHangService.getAllKhachHang();
        }
        request.setAttribute("lstKhachHang", lstNew);
        request.getSession().setAttribute("lstKhachHang", lstNew);
        request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
    }

    private void deleteKhachHang(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        khachHangService.deleteKhachHangById(id);
        response.sendRedirect("/khach-hang/hien-thi");
    }

    private void viewUpdateKhachHang(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("khachHang", khachHangService.getKhachHangById(id));
        request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getSession().setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getRequestDispatcher("/views/khachhang/view-update.jsp").forward(request, response);
    }

    private void deTailKhachHang(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        request.setAttribute("khachHang", khachHangService.getKhachHangById(id));
        request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getSession().setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getSession().setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/khach-hang/add")) {
            this.addKhachHang(request, response);
        } else if (uri.contains("/khach-hang/update")) {
            this.updateKhachHang(request, response);
        }
    }

    private void addKhachHang(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        KhachHang entity = new KhachHang();
        String tenKhachHang = request.getParameter("tenKhachHang");
        String soDienThoai = request.getParameter("soDienThoai");
        String email = request.getParameter("email");
        String ngaySinhStr = request.getParameter("ngaySinh");
        if (tenKhachHang == null || tenKhachHang.isBlank()) {
            request.setAttribute("errorTenKhachHang", "Vui lòng nhập tên khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }
        if (soDienThoai == null || soDienThoai.isBlank()) {
            request.setAttribute("errorSoDienThoai", "Vui lòng nhập số điện thoại khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        if (email == null || email.isBlank()) {
            request.setAttribute("errorEmail", "Vui lòng nhập email khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            Date ngaySinh = sdf.parse(ngaySinhStr);
            entity.setNgaySinh(ngaySinh);
        } catch (Exception e) {
            request.setAttribute("errorDate", "Ngày sinh không đúng định dạng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        entity.setEmail(email);
        entity.setHoTen(tenKhachHang);
        entity.setSoDienThoai(soDienThoai);
        entity.setNgayMuaCuoi(new Date());
        entity.setTaoBoi("Hệ thống");

        khachHangService.addKhachHang(entity);
        try {
            String subject = "Cảm ơn bạn đã mua hàng tại Minh Hiếu Store";

            String body = "<!DOCTYPE html>" +
                    "<html lang='vi'>" +
                    "<head>" +
                    "<meta charset='UTF-8'>" +
                    "<title>Minh Hiếu Store</title>" +
                    "</head>" +
                    "<body style='font-family: Arial, sans-serif; background-color: #f4f4f4; margin: 0; padding: 0;'>" +
                    "<table align='center' width='600' style='background-color: #ffffff; padding: 20px; border-radius: 10px;'>" +
                    "<tr>" +
                    "<td style='text-align: center;'>" +
                    "</td>" +
                    "</tr>" +
                    "<tr>" +
                    "<td style='padding: 20px; color: #333333;'>" +
                    "<h2 style='color: #d35400;'>Cảm ơn " + tenKhachHang + " đã mua hàng!</h2>" +
                    "<p>Cảm ơn bạn đã tin tưởng và mua sắm tại <b>Minh Hiếu Store</b>.</p>" +
                    "<p>Chúng tôi hy vọng bạn hài lòng với sản phẩm và dịch vụ của chúng tôi.</p>" +
                    "<p style='color: #888888; font-size: 12px;'>Nếu có thắc mắc hoặc cần hỗ trợ, vui lòng liên hệ với chúng tôi.</p>" +
                    "</td>" +
                    "</tr>" +
                    "<tr>" +
                    "<td style='text-align: center; padding: 10px; background-color: #d35400; color: #ffffff; border-radius: 0 0 10px 10px;'>" +
                    "Minh Hiếu Store © 2025" +
                    "</td>" +
                    "</tr>" +
                    "</table>" +
                    "</body>" +
                    "</html>";

            SendMailTest.sendMail(email, subject, body);
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("/khach-hang/hien-thi");
    }

    private void updateKhachHang(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        KhachHang entity = new KhachHang();
        String tenKhachHang = request.getParameter("tenKhachHang");
        String soDienThoai = request.getParameter("soDienThoai");
        String email = request.getParameter("email");
        String ngaySinhStr = request.getParameter("ngaySinh");
        if (tenKhachHang == null || tenKhachHang.isBlank()) {
            request.setAttribute("errorTenKhachHang", "Vui lòng nhập tên khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }
        if (soDienThoai == null || soDienThoai.isBlank()) {
            request.setAttribute("errorSoDienThoai", "Vui lòng nhập số điện thoại khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        if (email == null || email.isBlank()) {
            request.setAttribute("errorEmail", "Vui lòng nhập email khách hàng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            Date ngaySinh = sdf.parse(ngaySinhStr);
            entity.setNgaySinh(ngaySinh);
        } catch (Exception e) {
            request.setAttribute("errorDate", "Ngày sinh không đúng định dạng");
            request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
            request.getRequestDispatcher("/views/khachhang/khach-hang.jsp").forward(request, response);
            return;
        }

        entity.setId(Integer.parseInt(request.getParameter("id")));
        entity.setEmail(email);
        entity.setHoTen(tenKhachHang);
        entity.setSoDienThoai(soDienThoai);
        entity.setNgayMuaCuoi(new Date());
        entity.setTaoBoi("Hệ thống");

        khachHangService.updateKhachHang(entity);
        response.sendRedirect("/khach-hang/hien-thi");
    }


}