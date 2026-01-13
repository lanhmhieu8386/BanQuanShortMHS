package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.MauSac;
import com.example.assignment_1_sof3012.Repository.MauSacRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.MauSacRepositoryImpl;
import com.example.assignment_1_sof3012.Service.MauSacService;

import java.util.List;

public class MauSacServiceImpl implements MauSacService {
    private MauSacRepository repo = new MauSacRepositoryImpl();

    @Override
    public List<MauSac> getAllMauSac() {
        return repo.getAllMauSac();
    }

    @Override
    public void addMauSac(MauSac mauSac) {
        repo.addMauSac(mauSac);
    }
}
