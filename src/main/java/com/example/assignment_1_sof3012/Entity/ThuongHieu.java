package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "thuong_hieu")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ThuongHieu implements ThuocTinh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_thuong_hieu")
    private String maThuongHieu;

    @Column(name = "ten_thuong_hieu")
    private String tenThuongHieu;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa;

    @Override
    public String getMa() {
        return maThuongHieu;
    }

    @Override
    public String getTen() {
        return tenThuongHieu;
    }
}
