package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.HoaDon;

import java.util.Date;
import java.util.List;

public interface HoaDonService {
    public List<HoaDon> getAllHoaDon();

    HoaDon getHoaDonById(Integer id);

    List<HoaDon> searchHoaDon(String search);

    List<HoaDon> locTheoTrangThai(String trangThai);

    List<HoaDon> locTheoKhoangNgay(Date begin, Date end);
}
