package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "khach_hang")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KhachHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_khach_hang", updatable = false)
    private String maKhachHang; // Cho phép NULL -> mã tự sinh

    @Column(name = "ho_ten")
    private String hoTen;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @Column(name = "email")
    private String email;

    @Column(name = "ngay_sinh")
    private Date ngaySinh;

    @Column(name = "so_lan_mua", insertable = false, updatable = false)
    private Integer soLanMua;

    @Column(name = "ngay_mua_cuoi")
    private Date ngayMuaCuoi;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_tao", insertable = false, updatable = false)
    private Date ngayTao = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_cap_nhat", insertable = false)
    private Date ngayCapNhat = new Date();

    @Column(name = "tao_boi")
    private String taoBoi;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa = false;
}
