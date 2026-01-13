package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.DanhMuc;
import com.example.assignment_1_sof3012.Repository.DanhMucRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.DanhMucRepositoryImpl;
import com.example.assignment_1_sof3012.Service.DanhMucService;

import java.util.List;

public class DanhMucServiceImpl implements DanhMucService {
    private DanhMucRepository repo = new DanhMucRepositoryImpl();

    @Override
    public List<DanhMuc> getAllDanhMuc() {
        return repo.getAllDanhMuc();
    }

    @Override
    public DanhMuc getDanhMucById(Integer id) {
        return repo.getDanhMucById(id);
    }

    @Override
    public void addDanhMuc(DanhMuc danhMuc) {
        repo.addDanhMuc(danhMuc);
    }

    @Override
    public void updateDanhmuc(DanhMuc danhMuc) {
        repo.updateDanhmuc(danhMuc);
    }

    @Override
    public void removeDanhMuc(Integer id) {
        repo.removeDanhMuc(id);
    }
}
