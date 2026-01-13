package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.MauSac;

import java.util.List;

public interface MauSacRepository {
    List<MauSac> getAllMauSac();

    void addMauSac(MauSac mauSac);
}
