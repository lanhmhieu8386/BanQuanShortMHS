package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Entity.PhieuGiamGia;
import com.example.assignment_1_sof3012.Mails.SendMailTest;
import com.example.assignment_1_sof3012.Service.KhachHangGiamGiaService;
import com.example.assignment_1_sof3012.Service.KhachHangService;
import com.example.assignment_1_sof3012.Service.PhieuGiamGiaService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.KhachHangGiamGiaServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.KhachHangServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.PhieuGiamGiaServiceImpl;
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
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@WebServlet(name = "PhieuGiamGiaController", value = {
        "/phieu-giam-gia/hien-thi",
        "/phieu-giam-gia/view-add",
        "/phieu-giam-gia/add",
        "/phieu-giam-gia/view-update",
        "/phieu-giam-gia/update",
        "/phieu-giam-gia/search",
        "/phieu-giam-gia/filterbykieu",
        "/phieu-giam-gia/xuat-excel",
})
public class PhieuGiamGiaController extends HttpServlet {
    private PhieuGiamGiaService ser = new PhieuGiamGiaServiceImpl();
    private KhachHangService khachHangService = new KhachHangServiceImpl();
    private KhachHangGiamGiaService khachHangGiamGiaService = new KhachHangGiamGiaServiceImpl();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/phieu-giam-gia/hien-thi")) {
            this.hienThiPhieuGiamGia(request, response);
        } else if (uri.contains("/phieu-giam-gia/view-add")) {
            this.viewAdd(request, response);
        } else if (uri.contains("/phieu-giam-gia/view-update")) {
            this.viewUpdate(request, response);
        } else if (uri.contains("/phieu-giam-gia/search")) {
            this.search(request, response);
        } else if (uri.contains("/phieu-giam-gia/filterbykieu")) {
            this.locTheoKieuGiam(request, response);
        } else if (uri.contains("/phieu-giam-gia/xuat-excel")) {
            this.xuatExcel(request, response);
        }
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<PhieuGiamGia> lstPhieuGiamGia = (List<PhieuGiamGia>) request.getSession().getAttribute("lstPhieuGiamGia");
        if (lstPhieuGiamGia == null) {
            lstPhieuGiamGia = new ArrayList<>();
        }
        System.out.println("Session lstPhieuGiamGia: " + lstPhieuGiamGia);
        System.out.println("Size: " + (lstPhieuGiamGia != null ? lstPhieuGiamGia.size() : 0));
        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách hóa đơn");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Mã Phiếu");
        header.createCell(1).setCellValue("Tên Phiếu");
        header.createCell(2).setCellValue("Số lượng");
        header.createCell(3).setCellValue("Kiểu giảm giá");
        header.createCell(4).setCellValue("Ngày bắt đầu");
        header.createCell(5).setCellValue("Ngày kết thúc");
        header.createCell(5).setCellValue("Giá trị đơn tối thiểu");
        header.createCell(5).setCellValue("Giá trị triết khấu tối đa");
        header.createCell(5).setCellValue("Giá trị triết khấu");

        // Data
        int rowIdx = 1;
        for (PhieuGiamGia pgg : lstPhieuGiamGia) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(pgg.getMaGiamGia());
            row.createCell(1).setCellValue(pgg.getTenGiamGia());
            row.createCell(2).setCellValue(pgg.getSoLuong());
            row.createCell(3).setCellValue(pgg.getKieuGiamGia());
            row.createCell(4).setCellValue(pgg.getNgayBatDau());
            row.createCell(5).setCellValue(pgg.getNgayKetThuc());
            row.createCell(5).setCellValue(pgg.getGiaTriDonHangToiThieu().doubleValue());
            row.createCell(5).setCellValue(pgg.getGiaTriChietKhauToiDa().doubleValue());
            row.createCell(5).setCellValue(pgg.getGiaTriChietKhau().doubleValue());
        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=phieu-giam-gia.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void locTheoKieuGiam(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String trangThai = request.getParameter("trangThai");
        List<PhieuGiamGia> lst;

        if (trangThai == null || trangThai.isEmpty()) {
            lst = ser.getAllPhieuGiamGia(); // tất cả
        } else {
            lst = ser.getByKieuGiamGia(trangThai); // chỉ công khai hoặc riêng tư
        }

        request.setAttribute("lstPhieuGiamGia", lst);
        request.getSession().setAttribute("lstPhieuGiamGia", lst);
        request.getRequestDispatcher("/views/phieugiamgia/phieu-giam-gia.jsp").forward(request, response);
    }

    private void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<PhieuGiamGia> lstNew;
        if (keyword == null || keyword.isBlank()) {
            request.setAttribute("errorSearch", "Vui lòng nhập thông tin cần tìm");
            request.setAttribute("lstPhieuGiamGia", ser.getAllPhieuGiamGia());
            request.getRequestDispatcher("/views/phieugiamgia/phieu-giam-gia.jsp").forward(request, response);
            return;
        }
        lstNew = ser.searchPhieuGiamGia(keyword);
        request.setAttribute("lstPhieuGiamGia", lstNew);
        request.getSession().setAttribute("lstPhieuGiamGia", lstNew);
        request.getRequestDispatcher("/views/phieugiamgia/phieu-giam-gia.jsp").forward(request, response);
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        PhieuGiamGia pgg = ser.getPhieuGiamGiaById(id);
        request.setAttribute("pgg", pgg);

        // Lấy toàn bộ khách hàng
        List<KhachHang> lstKhachHang = khachHangService.getAllKhachHang();
        request.setAttribute("lstKhachHang", lstKhachHang);

        // Lấy danh sách khách hàng đã được chọn trong phiếu này
        List<KhachHang> lstKHGG = khachHangService.getKhachHangByIdPhieuGiamGia(id);
        Set<Integer> selectedKHIds = lstKHGG.stream()
                .map(KhachHang::getId)
                .collect(Collectors.toSet());
        request.setAttribute("selectedKHIds", selectedKHIds);

        request.getRequestDispatcher("/views/phieugiamgia/view-update.jsp").forward(request, response);
    }

    private void viewAdd(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("lstKhachHang", khachHangService.getAllKhachHang());
        request.getRequestDispatcher("/views/phieugiamgia/them-phieu-giam-gia.jsp").forward(request, response);
    }

    private void hienThiPhieuGiamGia(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<PhieuGiamGia> allSach = ser.getAllPhieuGiamGia(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<PhieuGiamGia> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstPhieuGiamGia", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("lstPhieuGiamGia", pagedSach);
        request.getRequestDispatcher("/views/phieugiamgia/phieu-giam-gia.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/phieu-giam-gia/add")) {
            this.addPhieuGiamGia(request, response);
        } else if (uri.contains("/phieu-giam-gia/update")) {
            this.updatePhieuGiamGia(request, response);
        }
    }

    private void updatePhieuGiamGia(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Integer id = Integer.parseInt(request.getParameter("id"));
        PhieuGiamGia entity = ser.getPhieuGiamGiaById(id);
        String tenGiamGia = request.getParameter("tenGiamGia");
        String kieuGiamGia = request.getParameter("kieuGiamGia");
        String giaTriDonHangToiThieu = request.getParameter("giaTriDonHangToiThieu");
        String giaTriChietKhauToiDa = request.getParameter("giaTriChietKhauToiDa");
        String soLuong = request.getParameter("soLuong");
        String ngayBatDauString = request.getParameter("ngayBatDau");
        String ngayKetThucString = request.getParameter("ngayKetThuc");
        String loaiPhieu = request.getParameter("loaiPhieu");
        String giaTriTrietKhau = request.getParameter("giaTriTrietKhau");


        entity.setId(Integer.parseInt(request.getParameter("id")));
        entity.setTenGiamGia(tenGiamGia);
        entity.setKieuGiamGia(kieuGiamGia);
        entity.setGiaTriDonHangToiThieu(new BigDecimal(giaTriDonHangToiThieu));
        entity.setGiaTriChietKhauToiDa(new BigDecimal(giaTriChietKhauToiDa));
        entity.setSoLuong(Integer.parseInt(soLuong));
        entity.setPhuongThucGiamGia(loaiPhieu);
        entity.setGiaTriChietKhau(new BigDecimal(giaTriTrietKhau));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            entity.setNgayBatDau(sdf.parse(ngayBatDauString));
            entity.setNgayKetThuc(sdf.parse(ngayKetThucString));
        } catch (ParseException e) {
            request.setAttribute("errorDate", "Ngày không đúng định dạng");
            e.printStackTrace();
        }

        // Lấy danh sách khách được chọn
        String[] selected = request.getParameterValues("selectedKH");
        List<Integer> selectedKhach = selected != null
                ? Arrays.stream(selected).map(Integer::parseInt).collect(Collectors.toList())
                : null;

        List<KhachHang> selectedKHList = new ArrayList<>();
        if (selectedKhach != null) {
            for (Integer khId : selectedKhach) {
                KhachHang kh = khachHangService.getKhachHangById(khId);
                if (kh != null) {
                    selectedKHList.add(kh);

                    try {
                        // Lấy email khách
                        String emailKh = kh.getEmail();

                        // Nội dung mail
                        String subject = "Thông báo về phiếu giảm giá của bạn";
                        String body = "Xin chào " + kh.getHoTen() + ",<br/><br/>" +
                                "Phiếu giảm giá: <b>" + tenGiamGia + "</b> mà bạn nhận được đã được cập nhật hoặc tạo mới.<br/>" +
                                "Thông tin phiếu:<br/>" +
                                "Loại phiếu: " + loaiPhieu + "<br/>" +
                                "Giá trị đơn hàng tối thiểu: " + giaTriDonHangToiThieu + "<br/>" +
                                "Giá trị chiết khấu tối đa: " + giaTriChietKhauToiDa + "<br/>" +
                                "Số lượng: " + soLuong + "<br/>" +
                                "Ngày bắt đầu: " + ngayBatDauString + "<br/>" +
                                "Ngày kết thúc: " + ngayKetThucString + "<br/><br/>" +
                                "Hãy sử dụng phiếu trước khi hết hạn!";

                        SendMailTest.sendMail(emailKh, subject, body);

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        ser.updatePhieuGiamGia(entity, selectedKhach);

        response.sendRedirect("/phieu-giam-gia/hien-thi");
    }

    private void addPhieuGiamGia(HttpServletRequest request, HttpServletResponse response) throws IOException {
        PhieuGiamGia entity = new PhieuGiamGia();
        String tenGiamGia = request.getParameter("tenGiamGia");
        String kieuGiamGia = request.getParameter("kieuGiamGia");
        String giaTriDonHangToiThieu = request.getParameter("giaTriDonHangToiThieu");
        String giaTriChietKhauToiDa = request.getParameter("giaTriChietKhauToiDa");
        String soLuong = request.getParameter("soLuong");
        String ngayBatDauString = request.getParameter("ngayBatDau");
        String ngayKetThucString = request.getParameter("ngayKetThuc");
        String loaiPhieu = request.getParameter("loaiPhieu");
        String giaTriTrietKhau = request.getParameter("giaTriTrietKhau");
        String[] selectedKHIds = request.getParameterValues("selectedKH");

        entity.setTenGiamGia(tenGiamGia);
        entity.setKieuGiamGia(kieuGiamGia);
        entity.setGiaTriDonHangToiThieu(new BigDecimal(giaTriDonHangToiThieu));
        entity.setGiaTriChietKhauToiDa(new BigDecimal(giaTriChietKhauToiDa));
        entity.setSoLuong(Integer.parseInt(soLuong));
        entity.setPhuongThucGiamGia(loaiPhieu);
        entity.setGiaTriChietKhau(new BigDecimal(giaTriTrietKhau));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            entity.setNgayBatDau(sdf.parse(ngayBatDauString));
            entity.setNgayKetThuc(sdf.parse(ngayKetThucString));
        } catch (ParseException e) {
            request.setAttribute("errorDate", "Ngày không đúng định dạng");
            e.printStackTrace();
        }

        // Chuyển selectedKHIds thành List<KhachHang>
        List<KhachHang> selectedKHList = new ArrayList<>();
        if ("Riêng tư".equals(loaiPhieu) && selectedKHIds != null) {
            for (String khIdStr : selectedKHIds) {
                int khId = Integer.parseInt(khIdStr);
                KhachHang kh = khachHangService.getKhachHangById(khId);
                if (kh != null) selectedKHList.add(kh);
                try {
                    // Lấy email khách
                    String emailKh = kh.getEmail();

                    // Nội dung mail
                    String subject = "Chúc mừng! Bạn nhận được phiếu giảm giá";
                    String body = "Xin chào " + kh.getHoTen() + ",<br/><br/>" +
                            "Bạn vừa nhận được phiếu giảm giá: <b>" + tenGiamGia + "</b><br/>" +
                            "Loại phiếu: " + loaiPhieu + "<br/>" +
                            "Giá trị đơn hàng tối thiểu: " + giaTriDonHangToiThieu + "<br/>" +
                            "Giá trị chiết khấu tối đa: " + giaTriChietKhauToiDa + "<br/>" +
                            "Số lượng: " + soLuong + "<br/>" +
                            "Ngày bắt đầu: " + ngayBatDauString + "<br/>" +
                            "Ngày kết thúc: " + ngayKetThucString + "<br/><br/>" +
                            "Hãy sử dụng phiếu trước khi hết hạn!";

                    SendMailTest.sendMail(emailKh, subject, body); // dùng hàm sendMail HTML bạn đã có
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        // ✅ Gọi service 1 lần là xong
        ser.addPhieuGiamGia(entity, selectedKHList);

        response.sendRedirect("/phieu-giam-gia/hien-thi");
    }
}