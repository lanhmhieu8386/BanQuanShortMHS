package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "kieu_dang")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KieuDang implements ThuocTinh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_kieu_dang")
    private String maKieuDang;

    @Column(name = "ten_kieu_dang", nullable = false)
    private String tenKieuDang;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa = false;   // DEFAULT 0

    @Override
    public String getMa() {
        return maKieuDang;
    }

    @Override
    public String getTen() {
        return tenKieuDang;
    }
}
