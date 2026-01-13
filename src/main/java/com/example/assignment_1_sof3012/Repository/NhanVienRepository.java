package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.NhanVien;

import java.util.List;

public interface NhanVienRepository {

    public NhanVien login(String email, String password);

    List<NhanVien> getAllNhanVien();

    NhanVien getNhanVienById(Integer id);

    void addNhanVien(NhanVien nhanVien);

    void updateNhanVien(NhanVien nhanVien);

    void deleteNhanVienById(Integer id);

    List<NhanVien> searchNhanVien(String key, Integer idVaiTro);
}
