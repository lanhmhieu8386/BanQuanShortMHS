package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "kich_co")
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class KichCo implements ThuocTinh {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_kich_co")
    private String maKichCo;

    @Column(name = "ten_kich_co")
    private String tenKichCo;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa;

    @Override
    public String getMa() {
        return maKichCo;
    }

    @Override
    public String getTen() {
        return tenKichCo;
    }
}
