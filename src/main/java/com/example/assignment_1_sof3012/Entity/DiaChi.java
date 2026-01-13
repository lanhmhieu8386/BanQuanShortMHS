package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "dia_chi")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DiaChi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_dia_chi")
    private String maDiaChi;

    @ManyToOne
    @JoinColumn(name = "id_khach_hang", nullable = false) // FK -> khach_hang(id)
    private KhachHang khachHang;

    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @Column(name = "thanh_pho")
    private String thanhPho;

    @Column(name = "huyen")
    private String huyen;

    @Column(name = "dia_chi_mac_dinh")
    private Boolean diaChiMacDinh = false;

    @Column(name = "dia_chi_chi_tiet")
    private String diaChiChiTiet;

    @Column(name = "ngay_tao")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayTao = new Date();

    @Column(name = "ngay_cap_nhat")
    @Temporal(TemporalType.TIMESTAMP)
    private Date ngayCapNhat = new Date();

    @Column(name = "tao_boi")
    private String taoBoi;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai")
    private Boolean trangThai = true;
}
