package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "phieu_giam_gia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PhieuGiamGia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_giam_gia", updatable = false)
    private String maGiamGia;

    @Column(name = "ten_giam_gia")
    private String tenGiamGia;

    @Column(name = "so_luong")
    private Integer soLuong;

    @Column(name = "kieu_giam_gia")
    private String kieuGiamGia; // % hoặc tiền

    @Column(name = "ngay_bat_dau")
    private Date ngayBatDau;

    @Column(name = "ngay_ket_thuc")
    private Date ngayKetThuc;

    @Column(name = "gia_tri_don_hang_toi_thieu", precision = 18, scale = 2)
    private BigDecimal giaTriDonHangToiThieu;

    @Column(name = "gia_tri_chiet_khau_toi_da", precision = 18, scale = 2)
    private BigDecimal giaTriChietKhauToiDa;

    @Column(name = "gia_tri_chiet_khau", precision = 18, scale = 2)
    private BigDecimal giaTriChietKhau;

    @Column(name = "phuong_thuc_giam_gia")
    private String phuongThucGiamGia;

    @Column(name = "tao_boi")
    private String taoBoi;

    @Column(name = "trang_thai")
    private String trangThai;
}
