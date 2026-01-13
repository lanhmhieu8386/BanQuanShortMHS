package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.SanPham;

import java.util.List;

public interface SanPhamService {

    List<SanPham> getAllSanPham();

    SanPham getSanPhamById(Integer id);

    public void addSanPham(SanPham sanPham);

    void updateSanPham(SanPham sanPham);

    void deleteSanPham(Integer id);

    List<SanPham> searchSanPham(String keyword);

    List<SanPham> locTheoDanhmuc(Integer idDanhMuc);
}
