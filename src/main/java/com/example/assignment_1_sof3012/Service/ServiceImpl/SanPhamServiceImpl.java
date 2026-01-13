package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.SanPham;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.SanPhamRepositoryImpl;
import com.example.assignment_1_sof3012.Repository.SanPhamRepository;
import com.example.assignment_1_sof3012.Service.SanPhamService;

import java.util.List;

public class SanPhamServiceImpl implements SanPhamService {
    private SanPhamRepository repo = new SanPhamRepositoryImpl();

    @Override
    public List<SanPham> getAllSanPham() {
        return repo.getAllSanPham();
    }

    @Override
    public SanPham getSanPhamById(Integer id) {
        return repo.getSanPhamById(id);
    }

    @Override
    public void addSanPham(SanPham sanPham) {
        repo.addSanPham(sanPham);
    }

    @Override
    public void updateSanPham(SanPham sanPham) {
        repo.updateSanPham(sanPham);
    }

    @Override
    public void deleteSanPham(Integer id) {
        repo.deleteSanPham(id);
    }

    @Override
    public List<SanPham> searchSanPham(String keyword) {
        return repo.searchSanPham(keyword);
    }

    @Override
    public List<SanPham> locTheoDanhmuc(Integer idDanhMuc) {
        return repo.locTheoDanhmuc(idDanhMuc);
    }
}
