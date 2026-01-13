package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.SanPham;

import java.util.List;

public interface SanPhamRepository {

    List<SanPham> getAllSanPham();

    SanPham getSanPhamById(Integer id);

    void addSanPham(SanPham sanPham);

    void updateSanPham(SanPham sanPham);

    void deleteSanPham(Integer id);

    List<SanPham> searchSanPham(String keyword);

    List<SanPham> locTheoDanhmuc(Integer idDanhMuc);
}
