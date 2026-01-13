package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.KichCo;

import java.util.List;

public interface KichCoService {

    List<KichCo> getAllKichCo();

    void addKichCo(KichCo kichCo);
}
