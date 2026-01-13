package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.DanhMuc;

import java.util.List;

public interface DanhMucRepository {

    List<DanhMuc> getAllDanhMuc();

    DanhMuc getDanhMucById(Integer id);

    void addDanhMuc(DanhMuc danhMuc);

    void updateDanhmuc(DanhMuc danhMuc);

    void removeDanhMuc(Integer id);
}
