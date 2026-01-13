package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.ThuongHieu;

import java.util.List;

public interface ThuongHieuRepository {
    List<ThuongHieu> getAllThuongHieu();

    void addThuongHieu(ThuongHieu thuongHieu);
}
