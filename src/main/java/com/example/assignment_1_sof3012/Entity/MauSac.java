package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "mau_sac")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MauSac implements ThuocTinh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_mau")
    private String maMau;

    @Column(name = "ten_mau", nullable = false)
    private String tenMau;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa = false;

    @Override
    public String getMa() {
        return maMau;
    }

    @Override
    public String getTen() {
        return tenMau;
    }
}
