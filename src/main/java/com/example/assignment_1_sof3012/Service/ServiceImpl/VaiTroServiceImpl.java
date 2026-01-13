package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.VaiTro;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.VaiTroRepositoryImpl;
import com.example.assignment_1_sof3012.Repository.VaiTroRepository;
import com.example.assignment_1_sof3012.Service.VaiTroService;

import java.util.List;

public class VaiTroServiceImpl implements VaiTroService {
    private VaiTroRepository repo = new VaiTroRepositoryImpl();

    @Override
    public List<VaiTro> getAllVaiTro() {
        return repo.getAllVaiTro();
    }
}
