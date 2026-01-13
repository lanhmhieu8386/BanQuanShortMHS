package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Entity.PhieuGiamGia;
import com.example.assignment_1_sof3012.Repository.PhieuGiamGiaRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.PhieuGiamGiaRepositoryImpl;
import com.example.assignment_1_sof3012.Service.PhieuGiamGiaService;

import java.util.List;

public class PhieuGiamGiaServiceImpl implements PhieuGiamGiaService {
    private PhieuGiamGiaRepository repo = new PhieuGiamGiaRepositoryImpl();

    @Override
    public List<PhieuGiamGia> getAllPhieuGiamGia() {
        return repo.getAllPhieuGiamGia();
    }

    @Override
    public void addPhieuGiamGia(PhieuGiamGia phieuGiamGia, List<KhachHang> selectedKhachHang) {
        repo.addPhieuGiamGia(phieuGiamGia, selectedKhachHang);
    }


    @Override
    public PhieuGiamGia getPhieuGiamGiaById(Integer id) {
        return repo.getPhieuGiamGiaById(id);
    }

    @Override
    public void updatePhieuGiamGia(PhieuGiamGia phieuGiamGia, List<Integer> selectedKhachHang) {
        repo.updatePhieuGiamGia(phieuGiamGia, selectedKhachHang);
    }

    @Override
    public List<PhieuGiamGia> searchPhieuGiamGia(String keyword) {
        return repo.searchPhieuGiamGia(keyword);
    }

    @Override
    public List<PhieuGiamGia> getByKieuGiamGia(String kieuGiamGia) {
        return repo.getByKieuGiamGia(kieuGiamGia);
    }
}
