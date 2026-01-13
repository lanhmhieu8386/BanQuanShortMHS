package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.HoaDon;
import com.example.assignment_1_sof3012.Repository.HoaDonRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.HoaDonRepositoryImpl;
import com.example.assignment_1_sof3012.Service.HoaDonService;

import java.util.Date;
import java.util.List;

public class HoaDonServiceImpl implements HoaDonService {
    private HoaDonRepository repo = new HoaDonRepositoryImpl();

    @Override
    public List<HoaDon> getAllHoaDon() {
        return repo.getAllHoaDon();
    }

    @Override
    public HoaDon getHoaDonById(Integer id) {
        return repo.getHoaDonById(id);
    }

    @Override
    public List<HoaDon> searchHoaDon(String search) {
        return repo.searchHoaDon(search);
    }

    @Override
    public List<HoaDon> locTheoTrangThai(String trangThai) {
        return repo.locTheoTrangThai(trangThai);
    }

    @Override
    public List<HoaDon> locTheoKhoangNgay(Date begin, Date end) {
        return repo.locTheoKhoangNgay(begin, end);
    }
}
