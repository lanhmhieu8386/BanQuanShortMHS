package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.*;
import com.example.assignment_1_sof3012.QRCode.QRCodeHelper;
import com.example.assignment_1_sof3012.Service.*;
import com.example.assignment_1_sof3012.Service.ServiceImpl.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "SanPhamChiTietController", value = {
        "/san-pham-chi-tiet/hien-thi",
        "/san-pham-chi-tiet/add",
        "/san-pham-chi-tiet/detail",
        "/san-pham-chi-tiet/update",
        "/san-pham-chi-tiet/view-update",
        "/san-pham-chi-tiet/delete",
        "/san-pham-chi-tiet/search",
        "/san-pham-chi-tiet/quet-qr",
        "/san-pham-chi-tiet/xuat-excel",
        "/san-pham-chi-tiet/loc-theo-san-pham",
        "/san-pham-chi-tiet/loc-theo-thuong-hieu",
        "/san-pham-chi-tiet/loc-theo-mau-sac",
})
public class SanPhamChiTietController extends HttpServlet {
    private SanPhamChiTietService sanPhamChiTietService = new SanPhamChiTietServiceImpl();
    private SanPhamService sanPhamService = new SanPhamServiceImpl();
    private ThuongHieuService thuongHieuService = new ThuongHieuServiceImpl();
    private MauSacService mauSacService = new MauSacServiceImpl();
    private KichCoService kichCoService = new KichCoServiceImpl();
    private KieuDangService kieuDangService = new KieuDangServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/san-pham-chi-tiet/hien-thi")) {
            this.hienThi(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/detail")) {
            this.chiTietSanPhamChiTiet(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/quet-qr")) {
            this.quetQRCODE(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/view-update")) {
            this.viewUpdate(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/search")) {
            this.searchNhieuTruong(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/xuat-excel")) {
            this.xuatExcel(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/loc-theo-san-pham")) {
            this.locTheoSanPham(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/loc-theo-thuong-hieu")) {
            this.locTheoThuongHieu(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/loc-theo-mau-sac")) {
            this.locTheoMauSac(request, response);
        }
    }

    private void locTheoMauSac(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idMauSacStr = request.getParameter("idMauSac");
        List<SanPhamChiTiet> lstNew;
        if (idMauSacStr != null && !idMauSacStr.isBlank()) {
            Integer idMauSac = Integer.parseInt(idMauSacStr);
            lstNew = sanPhamChiTietService.locTheoMauSac(idMauSac);
            request.setAttribute("selectedMauSac", idMauSac);
        } else {
            lstNew = sanPhamChiTietService.getAllSanPhamChiTiet();
            request.setAttribute("selectedMauSac", null);
        }
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", lstNew);
        request.getSession().setAttribute("lstSanPhamChiTiet", lstNew);
        request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
    }

    private void locTheoThuongHieu(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idThuongHieuStr = request.getParameter("idThuongHieu");
        List<SanPhamChiTiet> lstNew;
        if (idThuongHieuStr != null && !idThuongHieuStr.isBlank()) {
            Integer idThuongHieu = Integer.parseInt(idThuongHieuStr);
            lstNew = sanPhamChiTietService.locTheoThuongHieu(idThuongHieu);
            request.setAttribute("selectedThuongHieu", idThuongHieu);
        } else {
            lstNew = sanPhamChiTietService.getAllSanPhamChiTiet();
            request.setAttribute("selectedThuongHieu", null);
        }
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", lstNew);
        request.getSession().setAttribute("lstSanPhamChiTiet", lstNew);
        request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
    }

    private void locTheoSanPham(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idSanPhamStr = request.getParameter("idSanPham");
        List<SanPhamChiTiet> lstNew;

        if (idSanPhamStr != null && !idSanPhamStr.isBlank()) {
            Integer idSanPham = Integer.parseInt(idSanPhamStr);
            lstNew = sanPhamChiTietService.locTheoSanPham(idSanPham);
            request.setAttribute("selectedSanPham", idSanPham);
        } else {
            lstNew = sanPhamChiTietService.getAllSanPhamChiTiet();
            request.setAttribute("selectedSanPham", null);
        }
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", lstNew);
        request.getSession().setAttribute("lstSanPhamChiTiet", lstNew);
        request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<SanPhamChiTiet> lstSanPhamChiTiet = (List<SanPhamChiTiet>) request.getSession().getAttribute("lstSanPhamChiTiet");
        if (lstSanPhamChiTiet == null) {
            lstSanPhamChiTiet = new ArrayList<>();
        }

        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách hóa đơn");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Mã sản phẩm");
        header.createCell(2).setCellValue("Tên sản phẩm");
        header.createCell(3).setCellValue("Màu");
        header.createCell(4).setCellValue("Kích cỡ");
        header.createCell(5).setCellValue("Kiểu dáng");
        header.createCell(6).setCellValue("Giá");
        header.createCell(7).setCellValue("Giá sau giảm");
        header.createCell(8).setCellValue("Số lượng");

// Data
        int rowIdx = 1;
        for (SanPhamChiTiet spct : lstSanPhamChiTiet) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(spct.getId());
            row.createCell(1).setCellValue(spct.getMaAoChiTiet());    // Mã
            row.createCell(2).setCellValue(spct.getSanPham().getTenSanPham());   // Tên
            row.createCell(3).setCellValue(spct.getMauSac().getTenMau());                       // Màu
            row.createCell(4).setCellValue(spct.getKichCo().getTenKichCo());                    // Kích cỡ
            row.createCell(5).setCellValue(spct.getKieuDang().getTenKieuDang());                  // Kiểu dáng
            row.createCell(6).setCellValue(spct.getGia().doubleValue());         // Giá
            row.createCell(7).setCellValue(spct.getGiaSauGiam().doubleValue());  // Giá sau giảm
            row.createCell(8).setCellValue(spct.getSoLuong());                   // Số lượng
        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=san-pham.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void searchNhieuTruong(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idSPCT = null;
        String idSPCTStr = request.getParameter("idSPCT");
        String giaMinStr = request.getParameter("giaMin");
        String giaMaxStr = request.getParameter("giaMax");
        String keyword = request.getParameter("keyword");
        if (idSPCTStr != null && !idSPCTStr.isEmpty()) {
            idSPCT = Integer.parseInt(idSPCTStr);
        }


        List<SanPhamChiTiet> lstNew;
        if (keyword != null && !keyword.isEmpty()) {
            lstNew = sanPhamChiTietService.searchSanPhamChiTiet(keyword);
        } else if (idSPCT != null) {
            lstNew = sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSPCT);
        } else if (giaMinStr != null && !giaMinStr.isBlank() && giaMaxStr != null && !giaMaxStr.isBlank()) {
            Double giaMin = Double.parseDouble(giaMinStr);
            Double giaMax = Double.parseDouble(giaMaxStr);
            lstNew = sanPhamChiTietService.searchByKhoangGia(giaMin, giaMax);
        } else {
            lstNew = new ArrayList<>();
        }

        Integer idSanPham = null;
        String idSanPhamStr = request.getParameter("idSanPham");
        if (idSanPhamStr != null && !idSanPhamStr.isEmpty()) {
            idSanPham = Integer.parseInt(idSanPhamStr);
        }

        request.setAttribute("spct", idSPCT != null ? sanPhamChiTietService.getSanPhamChiTietById(idSPCT) : null);
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", lstNew);
        request.getSession().setAttribute("lstSanPhamChiTiet", lstNew);

        request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
    }

    private void viewUpdate(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idSPCT = null;
        int idSanPham = 0;
        idSPCT = Integer.parseInt(request.getParameter("idSPCT"));
        idSanPham = Integer.parseInt(request.getParameter("idSanPham"));
        request.setAttribute("spct", sanPhamChiTietService.getSanPhamChiTietById(idSPCT));
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));

        request.getRequestDispatcher("/views/sanphamchitiet/view-update.jsp").forward(request, response);
    }

    private void quetQRCODE(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maAoChiTiet = request.getParameter("ma");
        if (maAoChiTiet != null && !maAoChiTiet.isBlank()) {
            SanPhamChiTiet spct = sanPhamChiTietService.getByQRCode(maAoChiTiet);
            request.setAttribute("spct", spct);
        }
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.getRequestDispatcher("/views/qrscanner/qr-scan.jsp").forward(request, response);
    }

    private void chiTietSanPhamChiTiet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maAoChiTiet = request.getParameter("maAoChiTiet");
        Integer idSPCT = null;
        int idSanPham = 0;

        if (maAoChiTiet != null && !maAoChiTiet.isEmpty()) {
            // QR case: lấy idSPCT từ maAoChiTiet
            idSPCT = sanPhamChiTietService.getIdByMaAoChiTiet(maAoChiTiet);
            if (idSPCT != null) {
                idSanPham = sanPhamChiTietService.getSanPhamIdByIdSPCT(idSPCT);
            }
        } else {
            // Click bình thường
            idSPCT = Integer.parseInt(request.getParameter("idSPCT"));
            idSanPham = Integer.parseInt(request.getParameter("idSanPham"));
        }

        System.out.println("DEBUG: idSPCT = " + idSPCT);
        System.out.println("DEBUG: idSanPham = " + idSanPham);

        request.setAttribute("spct", sanPhamChiTietService.getSanPhamChiTietById(idSPCT));
        request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
        request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
        request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
        request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
        request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
        request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
        request.getSession().setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
        request.getRequestDispatcher("/views/sanphamchitiet/view-chi-tiet.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String idSanPhamStr = request.getParameter("idSanPham");
            int idSanPham = Integer.parseInt(idSanPhamStr);
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
            request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
            request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
            request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getSession().setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/san-pham-chi-tiet/add")) {
            this.addSanPhamChiTiet(request, response);
        } else if (uri.contains("/san-pham-chi-tiet/update")) {
            this.update(request, response);
        }
    }

    private void update(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        Integer id = Integer.parseInt(request.getParameter("idSPCT")); // id SPCT cần update
        SanPhamChiTiet entity = sanPhamChiTietService.getSanPhamChiTietById(id); // Lấy entity từ DB
        System.out.println("Trước update: " + entity.getSoLuong() + ", " + entity.getGia());
        String soLuong = request.getParameter("soLuong");
        String gia = request.getParameter("donGia");
        Integer idSanPham = Integer.parseInt(request.getParameter("idSanPham"));
        System.out.println("soLuong = " + request.getParameter("soLuong"));
        System.out.println("gia = " + request.getParameter("gia"));
        System.out.println("idSPCT = " + request.getParameter("idSPCT"));
        if (soLuong == null || soLuong.isBlank()) {
            request.setAttribute("erorSoLuong", "Vui lòng nhập số lượng");
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
            request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
            request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
            request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
            return;
        }

        if (gia == null || gia.isBlank()) {
            request.setAttribute("errorGia", "Vui lòng nhập giá");
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
            request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
            request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
            request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
            return;
        }

        // Gán giá và số lượng
        entity.setSoLuong(Integer.parseInt(soLuong));
        entity.setGia(new BigDecimal(gia));
        entity.setSoLuongTon(Integer.parseInt(soLuong));
        entity.setGiaSauGiam(new BigDecimal(gia));

        // Gán khóa ngoại
        SanPham sanPham = new SanPham();
        sanPham.setId(idSanPham);
        entity.setSanPham(sanPham);

        KichCo kichCo = new KichCo();
        kichCo.setId(Integer.parseInt(request.getParameter("idKichCo")));
        entity.setKichCo(kichCo);

        KieuDang kieuDang = new KieuDang();
        kieuDang.setId(Integer.parseInt(request.getParameter("idKieuDang")));
        entity.setKieuDang(kieuDang);

        MauSac mauSac = new MauSac();
        mauSac.setId(Integer.parseInt(request.getParameter("idMauSac")));
        entity.setMauSac(mauSac);

        entity.setNguoiTao("Hệ thống");

        // Gọi service update
        sanPhamChiTietService.updateSanPhamChiTiet(entity);

        response.sendRedirect("/san-pham-chi-tiet/hien-thi?idSanPham=" + idSanPham);
    }

    private void addSanPhamChiTiet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SanPhamChiTiet entity = new SanPhamChiTiet();
        String soLuong = request.getParameter("soLuong");
        String gia = request.getParameter("gia");
        String idSanPhamStr = request.getParameter("idSanPham");
        Integer idSanPham = Integer.parseInt(idSanPhamStr);

        if (soLuong == null || soLuong.isBlank()) {
            request.setAttribute("erorSoLuong", "Vui lòng nhập số lượng");
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
            request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
            request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
            request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
            return;
        }
        if (gia == null || gia.isBlank()) {
            request.setAttribute("errorGia", "Vui lòng nhập số lượng");
            request.setAttribute("lstSanPham", sanPhamService.getAllSanPham());
            request.setAttribute("lstThuongHieu", thuongHieuService.getAllThuongHieu());
            request.setAttribute("lstMauSac", mauSacService.getAllMauSac());
            request.setAttribute("lstKichCo", kichCoService.getAllKichCo());
            request.setAttribute("lstKieuDang", kieuDangService.getAllKieuDang());
            request.setAttribute("lstSanPhamChiTiet", sanPhamChiTietService.getSanPhamChiTietByIdSanPham(idSanPham));
            request.getRequestDispatcher("/views/sanphamchitiet/san-pham-chi-tiet.jsp").forward(request, response);
            return;
        }
        entity.setSoLuong(Integer.parseInt(soLuong));
        entity.setGia(new BigDecimal(gia));

        SanPham sanPham = new SanPham();
        sanPham.setId(Integer.parseInt(request.getParameter("idSanPham")));
        entity.setSanPham(sanPham);
        KichCo kichCo = new KichCo();
        kichCo.setId(Integer.parseInt(request.getParameter("idKichCo")));
        entity.setKichCo(kichCo);
        KieuDang kieuDang = new KieuDang();
        kieuDang.setId(Integer.parseInt(request.getParameter("idKieuDang")));
        entity.setKieuDang(kieuDang);
        MauSac mauSac = new MauSac();
        mauSac.setId(Integer.parseInt(request.getParameter("idMauSac")));
        entity.setMauSac(mauSac);
        entity.setSoLuongTon(Integer.parseInt(soLuong));
        entity.setNguoiTao("Hệ thống");
        entity.setGiaSauGiam(new BigDecimal(gia));

        sanPhamChiTietService.addSanPhamChiTiet(entity);

        String qrFolderPath = "D:/SOF3012/ASSIGNMENT_1_SOF3012/src/main/webapp/qrcode";

        File qrDir = new File(qrFolderPath);
        if (!qrDir.exists()) {
            qrDir.mkdirs();
        }
        String qrText = entity.getMaAoChiTiet();
        String filePath = qrFolderPath + "/" + qrText + ".png";
        QRCodeHelper.generateQRCodeImage(qrText, 200, 200, filePath);

        response.sendRedirect("/san-pham-chi-tiet/hien-thi?idSanPham=" + idSanPham);
    }
}