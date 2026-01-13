package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.ThuongHieu;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.ThuongHieuRepositoryImpl;
import com.example.assignment_1_sof3012.Repository.ThuongHieuRepository;
import com.example.assignment_1_sof3012.Service.ThuongHieuService;

import java.util.List;

public class ThuongHieuServiceImpl implements ThuongHieuService {
    private ThuongHieuRepository repo = new ThuongHieuRepositoryImpl();

    @Override
    public List<ThuongHieu> getAllThuongHieu() {
        return repo.getAllThuongHieu();
    }

    @Override
    public void addThuongHieu(ThuongHieu thuongHieu) {
        repo.addThuongHieu(thuongHieu);
    }
}
