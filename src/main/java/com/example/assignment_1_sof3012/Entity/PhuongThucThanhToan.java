package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "phuong_thuc_thanh_toan")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PhuongThucThanhToan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_phuong_thuc")
    private String maPhuongThuc; // Trigger tự sinh mã

    @Column(name = "ten_phuong_thuc", nullable = false)
    private String tenPhuongThuc;

    @Column(name = "loai_phuong_thuc")
    private String loaiPhuongThuc;

    @Column(name = "mo_ta")
    private String moTa;

    @Column(name = "trang_thai_hoat_dong")
    private Boolean trangThaiHoatDong = true;
}
