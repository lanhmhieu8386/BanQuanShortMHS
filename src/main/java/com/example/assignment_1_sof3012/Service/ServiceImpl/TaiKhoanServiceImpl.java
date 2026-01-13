package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.TaiKhoan;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.TaiKhoanRepositoryImpl;
import com.example.assignment_1_sof3012.Repository.TaiKhoanRepository;
import com.example.assignment_1_sof3012.Service.TaiKhoanService;

public class TaiKhoanServiceImpl implements TaiKhoanService {
    private TaiKhoanRepository taiKhoanRepository = new TaiKhoanRepositoryImpl();

    @Override
    public void addTaiKhoan(TaiKhoan taiKhoan) {
        taiKhoanRepository.addTaiKhoan(taiKhoan);
    }
}
