package com.example.assignment_1_sof3012.Controller;

import com.example.assignment_1_sof3012.Entity.HoaDon;
import com.example.assignment_1_sof3012.Service.HoaDonChiTietService;
import com.example.assignment_1_sof3012.Service.HoaDonService;
import com.example.assignment_1_sof3012.Service.ServiceImpl.HoaDonChiTietServiceImpl;
import com.example.assignment_1_sof3012.Service.ServiceImpl.HoaDonServiceImpl;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebServlet(name = "HoaDonController", value = {
        "/hoa-don/hien-thi",
        "/hoa-don/in-hoa-don",
        "/hoa-don/search",
        "/hoa-don/xuat-excel",
        "/hoa-don/detail",
        "/hoa-don/loc-theo-ngay",
        "/hoa-don/loc-theo-trang-thai",

})
public class HoaDonController extends HttpServlet {
    private HoaDonService hoaDonService = new HoaDonServiceImpl();
    private HoaDonChiTietService hoaDonChiTietService = new HoaDonChiTietServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hoa-don/hien-thi")) {
            this.hienThi(request, response);
        } else if (uri.contains("/hoa-don/in-hoa-don")) {
            this.inHoaDon(request, response);
        } else if (uri.contains("/hoa-don/detail")) {
            this.detailHoaDon(request, response);
        } else if (uri.contains("/hoa-don/search")) {
            this.timKiemNhieuTruong(request, response);
        } else if (uri.contains("/hoa-don/loc-theo-trang-thai")) {
            this.locTheoTrangThai(request, response);
        } else if (uri.contains("/hoa-don/loc-theo-ngay")) {
            this.locTheoNgay(request, response);
        } else if (uri.contains("/hoa-don/xuat-excel")) {
            this.xuatExcel(request, response);
        }
    }

    private void xuatExcel(HttpServletRequest request, HttpServletResponse response) {
        // Lấy danh sách đang hiển thị trên table từ session
        List<HoaDon> lstHoaDon = (List<HoaDon>) request.getSession().getAttribute("lstHoaDon");
        if (lstHoaDon == null) {
            lstHoaDon = new ArrayList<>();
        }
        System.out.println("Session lstHoaDon: " + lstHoaDon);
        System.out.println("Size: " + (lstHoaDon != null ? lstHoaDon.size() : 0));
        // Tạo workbook và sheet
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách hóa đơn");

        // Header
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Khách hàng");
        header.createCell(2).setCellValue("Ngày tạo");
        header.createCell(3).setCellValue("Trạng thái");
        header.createCell(4).setCellValue("Tổng tiền");

        // Data
        int rowIdx = 1;
        for (HoaDon hd : lstHoaDon) {
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(hd.getId());
            row.createCell(1).setCellValue(hd.getKhachHang().getHoTen());
            row.createCell(2).setCellValue(hd.getNgayTao().toString());
            row.createCell(3).setCellValue(hd.getTrangThai());
            row.createCell(4).setCellValue(hd.getTongTien().doubleValue());
        }

        // Auto-size columns
        for (int i = 0; i < 5; i++) {
            sheet.autoSizeColumn(i);
        }

        // Set header để trình duyệt download
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=hoa-don.xlsx");

        try {
            workbook.write(response.getOutputStream());
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private void locTheoNgay(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String beginStr = request.getParameter("begin");
        String endStr = request.getParameter("end");

        List<HoaDon> lstNew;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);

        try {
            Date begin = (beginStr != null && !beginStr.isBlank()) ? sdf.parse(beginStr) : null;
            Date end = (endStr != null && !endStr.isBlank()) ? sdf.parse(endStr) : null;

            if (begin != null || end != null) {
                lstNew = hoaDonService.locTheoKhoangNgay(begin, end);
            } else {
                lstNew = hoaDonService.getAllHoaDon();
            }
        } catch (ParseException e) {
            e.printStackTrace();
            lstNew = hoaDonService.getAllHoaDon();
        }

        request.setAttribute("lstHoaDon", lstNew);
        request.getSession().setAttribute("lstHoaDon", lstNew);
        request.getRequestDispatcher("/views/hoadon/hoa-don.jsp").forward(request, response);
    }

    private void locTheoTrangThai(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String trangThai = request.getParameter("trangThai");
        List<HoaDon> lstNew;

        if (trangThai != null && !trangThai.trim().isEmpty()) {
            lstNew = hoaDonService.locTheoTrangThai(trangThai);
        } else {
            lstNew = hoaDonService.getAllHoaDon();
        }

        request.setAttribute("lstHoaDon", lstNew);
        request.getSession().setAttribute("lstHoaDon", lstNew);
        request.getRequestDispatcher("/views/hoadon/hoa-don.jsp").forward(request, response);
    }

    private void timKiemNhieuTruong(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String search = request.getParameter("search");
        List<HoaDon> lstHoaDonNew;
        if (search != null) {
            lstHoaDonNew = hoaDonService.searchHoaDon(search);
        } else {
            lstHoaDonNew = hoaDonService.getAllHoaDon();
        }
        request.setAttribute("lstHoaDon", lstHoaDonNew);
        request.getSession().setAttribute("lstHoaDon", lstHoaDonNew);
        request.getRequestDispatcher("/views/hoadon/hoa-don.jsp").forward(request, response);
    }

    private void inHoaDon(HttpServletRequest request, HttpServletResponse response) {
        try {
            Integer idHoaDon = Integer.parseInt(request.getParameter("idHoaDon"));

            var hoaDon = hoaDonService.getHoaDonById(idHoaDon);
            var lstCT = hoaDonChiTietService.getHoaDonChiTietByIdHoaDon(idHoaDon);

            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition",
                    "attachment; filename=hoa_don_" + hoaDon.getMaDonHang() + ".pdf");

            com.lowagie.text.Document document = new com.lowagie.text.Document();
            PdfWriter.getInstance(document, response.getOutputStream());

            document.open();

            // FONT
            var fontTitle = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 18, com.lowagie.text.Font.BOLD);

            var fontNormal = new com.lowagie.text.Font(
                    com.lowagie.text.Font.HELVETICA, 12, com.lowagie.text.Font.NORMAL);

            // TIÊU ĐỀ
            document.add(new Paragraph("HÓA ĐƠN BÁN HÀNG", fontTitle));
            document.add(new Paragraph("Mã hóa đơn: " + hoaDon.getMaDonHang(), fontNormal));
            document.add(new Paragraph("Khách hàng: " + hoaDon.getKhachHang().getHoTen(), fontNormal));
            document.add(new Paragraph("Địa chỉ giao: " + hoaDon.getDiaChiGiao(), fontNormal));
            document.add(new Paragraph("Ngày tạo: " + hoaDon.getNgayTao().toString(), fontNormal));
            document.add(new Paragraph(" "));

            // BẢNG SẢN PHẨM
            PdfPTable table = new PdfPTable(4);
            table.setWidths(new float[]{4, 1.5f, 2, 2});

            table.addCell("Sản phẩm");
            table.addCell("SL");
            table.addCell("Đơn giá");
            table.addCell("Thành tiền");

            for (var ct : lstCT) {
                table.addCell(ct.getSanPhamChiTiet().getSanPham().getTenSanPham());
                table.addCell(ct.getSoLuong().toString());
                table.addCell(ct.getDonGia().toString());
                BigDecimal thanhTien = ct.getDonGia().multiply(BigDecimal.valueOf(ct.getSoLuong()));
                table.addCell(String.valueOf(thanhTien));
            }

            document.add(table);
            document.add(new Paragraph(" "));

            // TỔNG TIỀN
            document.add(new Paragraph(
                    "Tổng tiền: " + hoaDon.getTongTien() + " ₫",
                    new com.lowagie.text.Font(Font.HELVETICA, 14, Font.BOLD)
            ));

            document.add(new Paragraph(" "));

            // QR CODE
            String qrData = "http://localhost:8080/hoa-don/detail?idHoaDon=" + idHoaDon;

            BitMatrix matrix = new MultiFormatWriter().encode(
                    qrData, BarcodeFormat.QR_CODE, 200, 200);

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(matrix, "PNG", baos);

            Image qrImg = Image.getInstance(baos.toByteArray());
            qrImg.scalePercent(50);

            document.add(new Paragraph("Quét mã để xem hóa đơn:", fontNormal));
            document.add(qrImg);

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void detailHoaDon(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Integer idHoaDon = Integer.parseInt(request.getParameter("idHoaDon"));
        request.setAttribute("lstHoaDonChiTiet", hoaDonChiTietService.getHoaDonChiTietByIdHoaDon(idHoaDon));
        request.setAttribute("lstHoaDon", hoaDonService.getAllHoaDon());
        request.getRequestDispatcher("/views/hoadon/view-hoa-don-chi-tiet.jsp").forward(request, response);
    }

    private void hienThi(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("lstHoaDon", hoaDonService.getAllHoaDon());
        request.getSession().setAttribute("lstHoaDon", hoaDonService.getAllHoaDon());
        request.getRequestDispatcher("/views/hoadon/hoa-don.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}