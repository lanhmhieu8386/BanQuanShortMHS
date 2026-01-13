package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Entity.PhieuGiamGia;

import java.util.List;

public interface PhieuGiamGiaRepository {

    List<PhieuGiamGia> getAllPhieuGiamGia();

    void addPhieuGiamGia(PhieuGiamGia phieuGiamGia, List<KhachHang> selectedKhachHang);

    PhieuGiamGia getPhieuGiamGiaById(Integer id);

    void updatePhieuGiamGia(PhieuGiamGia phieuGiamGia, List<Integer> selectedKhachHang);

    List<PhieuGiamGia> searchPhieuGiamGia(String keyword);

    List<PhieuGiamGia> getByKieuGiamGia(String kieuGiamGia);
}
