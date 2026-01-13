package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.KhachHang;

import java.util.List;

public interface KhachHangRepository {
    List<KhachHang> getAllKhachHang();

    void addKhachHang(KhachHang khachHang);

    KhachHang getKhachHangById(Integer id);

    void updateKhachHang(KhachHang khachHang);

    void deleteKhachHangById(Integer id);

    List<KhachHang> searchKhachHang(String key);

    List<KhachHang> getKhachHangByIdPhieuGiamGia(Integer idPhieuGiamGia);
}
