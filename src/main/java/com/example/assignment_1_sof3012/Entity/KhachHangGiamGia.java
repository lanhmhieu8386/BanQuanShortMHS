package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "khach_hang_giam_gia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KhachHangGiamGia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // FK -> phieu_giam_gia(id)
    @ManyToOne
    @JoinColumn(name = "id_giam_gia", nullable = false)
    private PhieuGiamGia phieuGiamGia;

    // FK -> khach_hang(id)
    @ManyToOne
    @JoinColumn(name = "id_khach_hang", nullable = false)
    private KhachHang khachHang;

    @Column(name = "thoi_diem_giam_gia")
    private Date thoiDiemGiamGia;

    @Column(name = "ho_ten")
    private String hoTen;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @Column(name = "email")
    private String email;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_tao")
    private Date ngayTao = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_cap_nhat")
    private Date ngayCapNhat = new Date();

    @Column(name = "tao_boi")
    private String taoBoi;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai_xoa")
    private Boolean trangThaiXoa = false;
}
