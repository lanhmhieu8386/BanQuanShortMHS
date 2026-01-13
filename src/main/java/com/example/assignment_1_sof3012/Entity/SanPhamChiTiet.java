package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "san_pham_chi_tiet")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class SanPhamChiTiet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // FK -> san_pham(id)
    @ManyToOne
    @JoinColumn(name = "id_san_pham", nullable = false)
    private SanPham sanPham;

    // FK -> mau_sac(id)
    @ManyToOne
    @JoinColumn(name = "id_mau_sac", nullable = false)
    private MauSac mauSac;

    // FK -> kich_co(id)
    @ManyToOne
    @JoinColumn(name = "id_kich_co", nullable = false)
    private KichCo kichCo;

    // FK -> kieu_dang(id)
    @ManyToOne
    @JoinColumn(name = "id_kieu_dang", nullable = false)
    private KieuDang kieuDang;

    @Column(name = "ma_ao_chi_tiet", insertable = false, updatable = false)
    private String maAoChiTiet;

    @Column(name = "so_luong", nullable = false)
    private Integer soLuong;

    @Column(name = "gia", precision = 18, scale = 2, nullable = false)
    private BigDecimal gia;

    @Column(name = "gia_sau_giam", precision = 18, scale = 2)
    private BigDecimal giaSauGiam;

    @Column(name = "trang_thai", insertable = false)
    private Boolean trangThai = true;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_tao", insertable = false)
    private Date ngayTao = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_cap_nhat", insertable = false)
    private Date ngayCapNhat = new Date();

    @Column(name = "nguoi_tao")
    private String nguoiTao;

    @Column(name = "cap_nhat_boi")
    private String capNhatBoi;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa = false;

    @Column(name = "so_luong_ton")
    private Integer soLuongTon;
}
