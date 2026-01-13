package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.HoaDonChiTiet;

import java.util.List;

public interface HoaDonChiTietService {
    List<HoaDonChiTiet> getHoaDonChiTietByIdHoaDon(Integer idHoaDon);
}
