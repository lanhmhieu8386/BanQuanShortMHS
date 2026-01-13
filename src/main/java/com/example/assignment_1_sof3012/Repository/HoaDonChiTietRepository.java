package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.HoaDonChiTiet;

import java.util.List;

public interface HoaDonChiTietRepository {

    List<HoaDonChiTiet> getHoaDonChiTietByIdHoaDon(Integer idHoaDon);
}
