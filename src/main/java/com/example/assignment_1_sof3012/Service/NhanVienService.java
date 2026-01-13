package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.NhanVien;

import java.util.List;

public interface NhanVienService {
    public NhanVien login(String email, String password);

    List<NhanVien> getAllNhanVien();

    NhanVien getNhanVienById(Integer id);

    void addNhanVien(NhanVien nhanVien);

    void updateNhanVien(NhanVien nhanVien);

    void deleteNhanVienById(Integer id);

    List<NhanVien> searchNhanVien(String key, Integer vaiTro);
}
