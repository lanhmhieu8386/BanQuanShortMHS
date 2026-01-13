package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.KichCo;
import com.example.assignment_1_sof3012.Repository.KichCoRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.KichCoRepositoryImpl;
import com.example.assignment_1_sof3012.Service.KichCoService;

import java.util.List;

public class KichCoServiceImpl implements KichCoService {
    private KichCoRepository repo = new KichCoRepositoryImpl();

    @Override
    public List<KichCo> getAllKichCo() {
        return repo.getAllKichCo();
    }

    @Override
    public void addKichCo(KichCo kichCo) {
        repo.addKichCo(kichCo);
    }
}
