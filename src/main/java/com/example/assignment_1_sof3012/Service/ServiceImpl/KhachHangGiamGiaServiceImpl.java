package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.KhachHangGiamGia;
import com.example.assignment_1_sof3012.Repository.KhachHangGiamGiaRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.KhachHangGiamGiaRepositoryImpl;
import com.example.assignment_1_sof3012.Service.KhachHangGiamGiaService;

public class KhachHangGiamGiaServiceImpl implements KhachHangGiamGiaService {
    private KhachHangGiamGiaRepository khachHangGiamGiaRepository = new KhachHangGiamGiaRepositoryImpl();

    @Override
    public void addKhachHangGiamGia(KhachHangGiamGia khachHangGiamGia) {
        khachHangGiamGiaRepository.addKhachHangGiamGia(khachHangGiamGia);
    }
}
