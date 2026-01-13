package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "hoa_don")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class HoaDon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // FK -> nhan_vien(id)
    @ManyToOne
    @JoinColumn(name = "id_nhan_vien")
    private NhanVien nhanVien;

    // FK -> khach_hang(id)
    @ManyToOne
    @JoinColumn(name = "id_khach_hang")
    private KhachHang khachHang;

    // FK -> phieu_giam_gia(id)
    @ManyToOne
    @JoinColumn(name = "id_giam_gia")
    private PhieuGiamGia phieuGiamGia;

    @Column(name = "ma_don_hang")
    private String maDonHang;

    @Column(name = "ten_nguoi_nhan")
    private String tenNguoiNhan;

    @Column(name = "sdt_nguoi_nhan")
    private String sdtNguoiNhan;

    @Column(name = "dia_chi_giao")
    private String diaChiGiao;

    @Column(name = "so_tien_giam_gia", precision = 18, scale = 2)
    private BigDecimal soTienGiamGia;

    @Column(name = "tong_tien", precision = 18, scale = 2)
    private BigDecimal tongTien;

    @Column(name = "kieu")
    private String kieu;

    @Column(name = "trang_thai")
    private String trangThai;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_tao")
    private Date ngayTao = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_cap_nhat")
    private Date ngayCapNhat = new Date();

    @Column(name = "nguoi_tao")
    private String nguoiTao;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai_xoa")
    private Boolean trangThaiXoa = false;
}
