package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.NhanVien;
import com.example.assignment_1_sof3012.Repository.NhanVienRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.NhanVienRepositoryImpl;
import com.example.assignment_1_sof3012.Service.NhanVienService;

import java.util.List;

public class NhanVienServiceImpl implements NhanVienService {
    private NhanVienRepository repo = new NhanVienRepositoryImpl();

    @Override
    public NhanVien login(String email, String password) {
        return repo.login(email, password);
    }

    @Override
    public List<NhanVien> getAllNhanVien() {
        return repo.getAllNhanVien();
    }

    @Override
    public NhanVien getNhanVienById(Integer id) {
        return repo.getNhanVienById(id);
    }

    @Override
    public void addNhanVien(NhanVien nhanVien) {
        repo.addNhanVien(nhanVien);
    }

    @Override
    public void updateNhanVien(NhanVien nhanVien) {
        repo.updateNhanVien(nhanVien);
    }

    @Override
    public void deleteNhanVienById(Integer id) {
        repo.deleteNhanVienById(id);
    }

    @Override
    public List<NhanVien> searchNhanVien(String key, Integer vaiTro) {
        return repo.searchNhanVien(key, vaiTro);
    }


}
