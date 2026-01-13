package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;

import java.util.List;

public interface SanPhamChiTietRepository {

    List<SanPhamChiTiet> getSanPhamChiTietByIdSanPham(Integer idSanPham);

    List<SanPhamChiTiet> getAllSanPhamChiTiet();

    void addSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet);

    void updateSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet);

    SanPhamChiTiet getSanPhamChiTietById(Integer idSanPhamChiTiet);

    SanPhamChiTiet getByQRCode(String maAoChiTiet);

    Integer getIdByMaAoChiTiet(String maAoChiTiet);

    Integer getSanPhamIdByIdSPCT(Integer idSPCT);

    List<SanPhamChiTiet> searchSanPhamChiTiet(String keyword);

    List<SanPhamChiTiet> getSPCTByIdDotGiamGia(Integer idDotGiamGia);

    List<SanPhamChiTiet> searchByKhoangGia(Double giaMin, Double giaMax);

    List<SanPhamChiTiet> locTheoSanPham(Integer idTheoSanPham);

    List<SanPhamChiTiet> locTheoThuongHieu(Integer idThuongHieu);

    List<SanPhamChiTiet> locTheoMauSac(Integer idMauSac);


}
