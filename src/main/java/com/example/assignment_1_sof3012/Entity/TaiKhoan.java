package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Date;

@Entity
@Table(name = "tai_khoan")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class TaiKhoan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_tai_khoan")
    private String maTaiKhoan;

    @Column(name = "email")
    private String email;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @Column(name = "mat_khau")
    private String matKhau;

    @Column(name = "ngay_tao", insertable = false)
    @Temporal(TemporalType.DATE)
    private Date ngayTao;

    @Column(name = "ngay_cap_nhat", insertable = false)
    @Temporal(TemporalType.DATE)
    private Date ngayCapNhat;

    @Column(name = "nguoi_tao")
    private String nguoiTao;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai_hoat_dong", insertable = false)
    private Boolean trangThaiHoatDong;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa;


}
