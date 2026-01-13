package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.KieuDang;

import java.util.List;

public interface KieuDangService {

    List<KieuDang> getAllKieuDang();

    void addKieuDang(KieuDang kieuDang);

}
