package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.KieuDang;

import java.util.List;

public interface KieuDangRepository {

    List<KieuDang> getAllKieuDang();

    void addKieuDang(KieuDang kieuDang);
}
