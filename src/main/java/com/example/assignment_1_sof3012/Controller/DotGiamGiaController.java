package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.DotGiamGia;
import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;
import com.example.assignment_1_sof3012.Service.DotGiamGiaService;
import com.example.assignment_1_sof3012.Service.SanPhamChiTietService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.DotGiamGiaServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.SanPhamChiTietServiceImpl;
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
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@WebServlet(name = "DotGiamGiaController", value = {
        "/dot-giam-gia/hien-thi",
        "/dot-giam-gia/view-add",
        "/dot-giam-gia/add",
        "/dot-giam-gia/update",
        "/dot-giam-gia/view-update",
        "/dot-giam-gia/deletesoft",
        "/dot-giam-gia/xuat-excel",
        "/dot-giam-gia/search",
        "/dot-giam-gia/loc-theo-trang-thai",
})
public class DotGiamGiaController extends HttpServlet {
    private DotGiamGiaService dotGiamGiaService = new DotGiamGiaServiceImpl();
    private SanPhamChiTietService sanPhamChiTietService = new SanPhamChiTietServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/dot-giam-gia/hien-thi")) {
            this.hienThi(request, response);
        } else if (uri.contains("/dot-giam-gia/view-add")) {
            this.viewThemDotGiamGia(request, response);
        } else if (uri.contains("/dot-giam-gia/view-update")) {
            this.viewUpdate(request, response);
        } else if (uri.contains("/dot-giam-gia/deletesoft")) {
            this.xoaMem(request, response);
        } else if (uri.contains("/dot-giam-gia/xuat-exce")) {
            this.xuatExcel(request, response);
        } else if (uri.contains("/dot-giam-gia/search")) {
            this.search(request, response);
        } else if (uri.contains("/dot-giam-gia/loc-theo-trang-thai")) {
            this.loc(request, response);
        }
    }

    private void loc(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String trangThai = request.getParameter("trangThai");
        List<DotGiamGia> lstNew;
        if (trangThai != null && !trangThai.isBlank()) {
            lstNew = dotGiamGiaService.locTheoTrangThai(trangThai);
        } else {
            lstNew = dotGiamGiaService.getAllDotGiamGia();
        }
        request.setAttribute("lstDotGiamGia", lstNew);
        request.getSession().setAttribute("lstDotGiamGia", lstNew);
        request.getRequestDispatcher("/views/dotgiamgia/dot-giam-gia.jsp").forward(request, response);
    }

    private void search(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");
        List<DotGiamGia> lstNew;
        if (search != null && !search.isBlank()) {
            lstNew = dotGiamGiaService.searchDotGiamGia(search);
        } else {
            lstNew = dotGiamGiaService.getAllDotGiamGia();
        }
        request.setAttribute("lstDotGiamGia", lstNew);
        request.getSession().setAttribute("lstDotGiamGia", lstNew);
        request.getRequestDispatcher("/views/dotgiamgia/dot-giam-gia.jsp").forward(request, response);
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<DotGiamGia> lstDotGiamGia = (List<DotGiamGia>) request.getSession().getAttribute("lstDotGiamGia");
        if (lstDotGiamGia == null) {
            lstDotGiamGia = new ArrayList<>();
        }

        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách hóa đơn");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Mã Phiếu");
        header.createCell(1).setCellValue("Tên Phiếu");
        header.createCell(2).setCellValue("Loại giảm giá");
        header.createCell(3).setCellValue("Số tiền giảm");
        header.createCell(4).setCellValue("Ngày bắt đầu");
        header.createCell(5).setCellValue("Ngày kết thúc");
        header.createCell(6).setCellValue("Mô tả");
        header.createCell(7).setCellValue("Trạng thái");

        // Data
        int rowIdx = 1;
        for (DotGiamGia pgg : lstDotGiamGia) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(pgg.getMaDotGiamGia());
            row.createCell(1).setCellValue(pgg.getTenDotGiamGia());
            row.createCell(2).setCellValue(pgg.getLoaiGiamGia());
            row.createCell(3).setCellValue(pgg.getSoTienGiam().doubleValue());
            row.createCell(4).setCellValue(pgg.getNgayBatDau());
            row.createCell(5).setCellValue(pgg.getNgayKetThuc());
            row.createCell(6).setCellValue(pgg.getMoTa());
            row.createCell(7).setCellValue(pgg.getTrangThai());

        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=dot-giam-gia.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void xoaMem(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idDotGiamGia = Integer.parseInt(request.getParameter("id"));
        dotGiamGiaService.deleteDotGiamGiaById(idDotGiamGia);
        request.setAttribute("lstDotGiamGia", dotGiamGiaService.getAllDotGiamGia());
        request.getRequestDispatcher("/views/dotgiamgia/dot-giam-gia.jsp").forward(request, response);

    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idDotGiamGia = Integer.parseInt(request.getParameter("idDotGiamGia"));

        DotGiamGia dotGiamGia = dotGiamGiaService.getDotGiamGiaById(idDotGiamGia);

        // Lấy tất cả SPCT
        List<SanPhamChiTiet> allSach = sanPhamChiTietService.getAllSanPhamChiTiet();

        // Pagination
        int page = 1;
        int recordsPerPage = 5;
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }
        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<SanPhamChiTiet> pagedSach = allSach.subList(start, end);
        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        List<SanPhamChiTiet> lstSPCTDaChon = sanPhamChiTietService.getSPCTByIdDotGiamGia(idDotGiamGia);
        List<Integer> selectedSPCTIds = lstSPCTDaChon.stream()
                .map(SanPhamChiTiet::getId)
                .collect(Collectors.toList());
        request.setAttribute("selectedSPCTIds", selectedSPCTIds);

        request.setAttribute("lstSPCT", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("dotGiamGia", dotGiamGia);
        request.setAttribute("selectedSPCTIds", selectedSPCTIds);
        request.setAttribute("lstDotGiamGia", dotGiamGiaService.getAllDotGiamGia());
        request.getSession().setAttribute("lstDotGiamGia", dotGiamGiaService.getAllDotGiamGia());
        request.getRequestDispatcher("/views/dotgiamgia/view-update-dgg.jsp").forward(request, response);
    }

    private void viewThemDotGiamGia(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<SanPhamChiTiet> allSach = sanPhamChiTietService.getAllSanPhamChiTiet(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<SanPhamChiTiet> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstSPCT", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);

        request.getRequestDispatcher("/views/dotgiamgia/view-add.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<DotGiamGia> allSach = dotGiamGiaService.getAllDotGiamGia(); // Lấy tất cả sách
        int page = 1; // Trang mặc định
        int recordsPerPage = 5; // Số phần tử/trang

        // Lấy số trang từ request nếu có
        String pageStr = request.getParameter("page");
        if (pageStr != null) {
            page = Integer.parseInt(pageStr);
        }

        int start = (page - 1) * recordsPerPage;
        int end = Math.min(start + recordsPerPage, allSach.size());
        List<DotGiamGia> pagedSach = allSach.subList(start, end);

        int totalPages = (int) Math.ceil(allSach.size() * 1.0 / recordsPerPage);

        request.setAttribute("lstDotGiamGia", pagedSach);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.getSession().setAttribute("lstDotGiamGia", pagedSach);
        request.getRequestDispatcher("/views/dotgiamgia/dot-giam-gia.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/dot-giam-gia/add")) {
            this.addDotGiamGia(request, response);
        } else if (uri.contains("/dot-giam-gia/update")) {
            this.updateDotGiamGia(request, response);
        }
    }

    private void updateDotGiamGia(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int idDotGiamGia = Integer.parseInt(request.getParameter("idDotGiamGia"));
        DotGiamGia dotGiamGia = dotGiamGiaService.getDotGiamGiaById(idDotGiamGia);

        String tenDotGiamGia = request.getParameter("tenDotGiamGia");
        String loaiGiamGia = request.getParameter("loaiGiamGia");
        String soTienGiam = request.getParameter("soTienGiam");
        String moTa = request.getParameter("moTa");
        String ngayBatDauStr = request.getParameter("ngayBatDau");
        String ngayKetThucStr = request.getParameter("ngayKetThuc");
        String[] selectedSPCTIds = request.getParameterValues("idSanPham");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date ngayBatDau = sdf.parse(ngayBatDauStr);
            Date ngayKetThuc = sdf.parse(ngayKetThucStr);
            dotGiamGia.setNgayBatDau(ngayBatDau);
            dotGiamGia.setNgayKetThuc(ngayKetThuc);
        } catch (ParseException e) {
            request.setAttribute("errorDate", "Ngày không đúng định dạng");
            response.sendRedirect("/dot-giam-gia/view-update?id=" + idDotGiamGia);
            return;
        }

        dotGiamGia.setTenDotGiamGia(tenDotGiamGia);
        dotGiamGia.setLoaiGiamGia(loaiGiamGia);
        dotGiamGia.setSoTienGiam(new BigDecimal(soTienGiam));
        dotGiamGia.setMoTa(moTa);

        List<SanPhamChiTiet> lstSPCT = new ArrayList<>();
        if (selectedSPCTIds != null) {
            for (String idStr : selectedSPCTIds) {
                int spctId = Integer.parseInt(idStr);
                SanPhamChiTiet spct = sanPhamChiTietService.getSanPhamChiTietById(spctId);

                // Tính giá sau giảm
                BigDecimal giaMoi = spct.getGia();
                BigDecimal soTienGiamBD = new BigDecimal(soTienGiam);
                if ("Phần trăm".equals(loaiGiamGia)) {
                    giaMoi = spct.getGia().subtract(spct.getGia().multiply(soTienGiamBD).divide(BigDecimal.valueOf(100)));
                } else {
                    giaMoi = spct.getGia().subtract(soTienGiamBD);
                }
                spct.setGiaSauGiam(giaMoi);
                sanPhamChiTietService.updateSanPhamChiTiet(spct);

                lstSPCT.add(spct);
            }
        }

        dotGiamGiaService.updateDotGiamGia(dotGiamGia, lstSPCT.stream().map(SanPhamChiTiet::getId).toList());
        response.sendRedirect("/dot-giam-gia/hien-thi");
    }

    private void addDotGiamGia(HttpServletRequest request, HttpServletResponse response) throws IOException {
        DotGiamGia dotGiamGia = new DotGiamGia();
        String tenDotGiamGia = request.getParameter("tenDotGiamGia");
        String loaiGiamGia = request.getParameter("loaiGiamGia");
        String soTienGiam = request.getParameter("soTienGiam");
        String moTa = request.getParameter("moTa");
        String ngayBatDauStr = request.getParameter("ngayBatDau");
        String ngayKetThucStr = request.getParameter("ngayKetThuc");
        String[] selectedSPCTIds = request.getParameterValues("idSanPham");

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        try {
            Date ngayBatDau = sdf.parse(ngayBatDauStr);
            Date ngayKetThuc = sdf.parse(ngayKetThucStr);
            dotGiamGia.setNgayBatDau(ngayBatDau);
            dotGiamGia.setNgayKetThuc(ngayKetThuc);
        } catch (ParseException e) {
            request.setAttribute("errorDate", "Ngày không đúng định dạng");
            response.sendRedirect("/dot-giam-gia/view-add");
            return;
        }

        List<SanPhamChiTiet> lstSPCT = new ArrayList<>();
        if (selectedSPCTIds != null) {
            for (String idStr : selectedSPCTIds) {
                int spctId = Integer.parseInt(idStr);
                SanPhamChiTiet spct = sanPhamChiTietService.getSanPhamChiTietById(spctId);

                // Tính giá sau giảm
                BigDecimal giaMoi = spct.getGia();
                BigDecimal soTienGiamBD = new BigDecimal(soTienGiam); // Chuyển String sang BigDecimal
                if ("Phần trăm".equals(loaiGiamGia)) {
                    giaMoi = spct.getGia().subtract(spct.getGia().multiply(soTienGiamBD).divide(BigDecimal.valueOf(100)));
                } else { // Theo tiền
                    giaMoi = spct.getGia().subtract(soTienGiamBD);
                }
                spct.setGiaSauGiam(giaMoi);
                sanPhamChiTietService.updateSanPhamChiTiet(spct);

                lstSPCT.add(spct);
            }

            dotGiamGia.setLoaiGiamGia(loaiGiamGia);
            dotGiamGia.setTenDotGiamGia(tenDotGiamGia);
            dotGiamGia.setSoTienGiam(new BigDecimal(soTienGiam));
            dotGiamGia.setMoTa(moTa);


            dotGiamGiaService.addDotGiamGia(dotGiamGia, lstSPCT);
            response.sendRedirect("/dot-giam-gia/hien-thi");
        }
    }
}