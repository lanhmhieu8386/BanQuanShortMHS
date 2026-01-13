package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.KieuDang;
import com.example.assignment_1_sof3012.Repository.KieuDangRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.KieuDangRepositoryImpl;
import com.example.assignment_1_sof3012.Service.KieuDangService;

import java.util.List;

public class KieuDangServiceImpl implements KieuDangService {

    private KieuDangRepository repo = new KieuDangRepositoryImpl();

    @Override
    public List<KieuDang> getAllKieuDang() {
        return repo.getAllKieuDang();
    }

    @Override
    public void addKieuDang(KieuDang kieuDang) {
        repo.addKieuDang(kieuDang);
    }
}
