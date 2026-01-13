package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;

import java.util.List;

public interface SanPhamChiTietService {
    List<SanPhamChiTiet> getSanPhamChiTietByIdSanPham(Integer idSanPham);

    void addSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet);

    SanPhamChiTiet getSanPhamChiTietById(Integer idSanPhamChiTiet);

    SanPhamChiTiet getByQRCode(String maAoChiTiet);

    Integer getIdByMaAoChiTiet(String maAoChiTiet);

    Integer getSanPhamIdByIdSPCT(Integer idSPCT);

    List<SanPhamChiTiet> searchSanPhamChiTiet(String keyword);

    List<SanPhamChiTiet> getAllSanPhamChiTiet();

    public void updateSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet);

    List<SanPhamChiTiet> getSPCTByIdDotGiamGia(Integer idDotGiamGia);

    List<SanPhamChiTiet> searchByKhoangGia(Double giaMin, Double giaMax);

    List<SanPhamChiTiet> locTheoSanPham(Integer idTheoSanPham);

    List<SanPhamChiTiet> locTheoThuongHieu(Integer idThuongHieu);

    List<SanPhamChiTiet> locTheoMauSac(Integer idMauSac);
}
