package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.KichCo;

import java.util.List;

public interface KichCoRepository {

    List<KichCo> getAllKichCo();

    void addKichCo(KichCo kichCo);
}
