package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.DanhMuc;

import java.util.List;

public interface DanhMucService {
    List<DanhMuc> getAllDanhMuc();

    DanhMuc getDanhMucById(Integer id);

    void addDanhMuc(DanhMuc danhMuc);

    void updateDanhmuc(DanhMuc danhMuc);

    void removeDanhMuc(Integer id);
}
