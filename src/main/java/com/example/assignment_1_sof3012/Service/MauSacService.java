package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.MauSac;

import java.util.List;

public interface MauSacService {

    List<MauSac> getAllMauSac();

    void addMauSac(MauSac mauSac);
}
