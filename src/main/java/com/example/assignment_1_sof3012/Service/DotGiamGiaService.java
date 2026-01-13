package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.DotGiamGia;
import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;

import java.util.List;

public interface DotGiamGiaService {
    List<DotGiamGia> getAllDotGiamGia();

    void addDotGiamGia(DotGiamGia dotGiamGia, List<SanPhamChiTiet> selectedSanPhamChiTiet);

    void updateDotGiamGia(DotGiamGia dotGiamGia, List<Integer> selectedSanPhamChiTiet);

    DotGiamGia getDotGiamGiaById(Integer id);

    void deleteDotGiamGiaById(Integer id);

    List<DotGiamGia> searchDotGiamGia(String search);

    List<DotGiamGia> locTheoTrangThai(String trangThai);
}
