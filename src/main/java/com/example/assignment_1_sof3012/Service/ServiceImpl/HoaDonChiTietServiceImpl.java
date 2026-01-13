package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.HoaDonChiTiet;
import com.example.assignment_1_sof3012.Repository.HoaDonChiTietRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.HoaDonChiTietRepositoryImpl;
import com.example.assignment_1_sof3012.Service.HoaDonChiTietService;

import java.util.List;

public class HoaDonChiTietServiceImpl implements HoaDonChiTietService {
    private HoaDonChiTietRepository hoaDonChiTietRepository = new HoaDonChiTietRepositoryImpl();

    @Override
    public List<HoaDonChiTiet> getHoaDonChiTietByIdHoaDon(Integer idHoaDon) {
        return hoaDonChiTietRepository.getHoaDonChiTietByIdHoaDon(idHoaDon);
    }
}
