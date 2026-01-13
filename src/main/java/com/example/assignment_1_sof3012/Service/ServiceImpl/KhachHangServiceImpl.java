package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Repository.KhachHangRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.KhachHangRepositoImpl;
import com.example.assignment_1_sof3012.Service.KhachHangService;

import java.util.List;

public class KhachHangServiceImpl implements KhachHangService {
    private KhachHangRepository repo = new KhachHangRepositoImpl();

    @Override
    public List<KhachHang> getAllKhachHang() {
        return repo.getAllKhachHang();
    }

    @Override
    public void addKhachHang(KhachHang khachHang) {
        repo.addKhachHang(khachHang);
    }

    @Override
    public KhachHang getKhachHangById(Integer id) {
        return repo.getKhachHangById(id);
    }

    @Override
    public void updateKhachHang(KhachHang khachHang) {
        repo.updateKhachHang(khachHang);
    }

    @Override
    public void deleteKhachHangById(Integer id) {
        repo.deleteKhachHangById(id);
    }

    @Override
    public List<KhachHang> searchKhachHang(String key) {
        return repo.searchKhachHang(key);
    }

    @Override
    public List<KhachHang> getKhachHangByIdPhieuGiamGia(Integer idPhieuGiamGia) {
        return repo.getKhachHangByIdPhieuGiamGia(idPhieuGiamGia);
    }
}
