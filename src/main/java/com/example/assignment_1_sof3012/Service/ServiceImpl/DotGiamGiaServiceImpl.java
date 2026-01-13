package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.DotGiamGia;
import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;
import com.example.assignment_1_sof3012.Repository.DotGiamGiaRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.DotGiamGiaRepositoryImpl;
import com.example.assignment_1_sof3012.Service.DotGiamGiaService;

import java.util.List;

public class DotGiamGiaServiceImpl implements DotGiamGiaService {
    private DotGiamGiaRepository repo = new DotGiamGiaRepositoryImpl();

    @Override
    public List<DotGiamGia> getAllDotGiamGia() {
        return repo.getAllDotGiamGia();
    }

    @Override
    public void addDotGiamGia(DotGiamGia dotGiamGia, List<SanPhamChiTiet> selectedSanPhamChiTiet) {
        repo.addDotGiamGia(dotGiamGia, selectedSanPhamChiTiet);
    }

    @Override
    public void updateDotGiamGia(DotGiamGia dotGiamGia, List<Integer> selectedSanPhamChiTiet) {
        repo.updateDotGiamGia(dotGiamGia, selectedSanPhamChiTiet);
    }

    @Override
    public DotGiamGia getDotGiamGiaById(Integer id) {
        return repo.getDotGiamGiaById(id);
    }

    @Override
    public void deleteDotGiamGiaById(Integer id) {
        repo.deleteDotGiamGiaById(id);
    }

    @Override
    public List<DotGiamGia> searchDotGiamGia(String search) {
        return repo.searchDotGiamGia(search);
    }

    @Override
    public List<DotGiamGia> locTheoTrangThai(String trangThai) {
        return repo.locTheoTrangThai(trangThai);
    }
}
