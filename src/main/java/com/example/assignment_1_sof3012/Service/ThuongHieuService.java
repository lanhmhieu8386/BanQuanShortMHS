package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.ThuongHieu;

import java.util.List;

public interface ThuongHieuService {
    List<ThuongHieu> getAllThuongHieu();

    void addThuongHieu(ThuongHieu thuongHieu);
}
