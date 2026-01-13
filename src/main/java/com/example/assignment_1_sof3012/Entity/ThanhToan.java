package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "thanh_toan")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ThanhToan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // FK -> hoa_don(id)
    @ManyToOne
    @JoinColumn(name = "id_hoa_don", nullable = false)
    private HoaDon hoaDon;

    // FK -> phuong_thuc_thanh_toan(id)
    @ManyToOne
    @JoinColumn(name = "id_phuong_thuc", nullable = false)
    private PhuongThucThanhToan phuongThucThanhToan;

    @Column(name = "ma_thanh_toan")
    private String maThanhToan;

    @Column(name = "phuong_thuc_thanh_toan")
    private String tenPhuongThucThanhToan;

    @Column(name = "tong_tien", precision = 18, scale = 2)
    private BigDecimal tongTien;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_tao")
    private Date ngayTao = new Date();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ngay_cap_nhat")
    private Date ngayCapNhat = new Date();

    @Column(name = "trang_thai")
    private String trangThai;
}
