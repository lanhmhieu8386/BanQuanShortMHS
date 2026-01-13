package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.ThuocTinh;
import com.example.assignment_1_sof3012.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ThuocTinhService {
    @Autowired
    private MauSacRepository mauSacRepo;

    @Autowired
    private KichCoRepository kichCoRepo;

    @Autowired
    private ChatLieuRepository chatLieuRepo;

    @Autowired
    private ThuongHieuRepository thuongHieuRepo;

    @Autowired
    private KieuDangRepository kieuDangRepo;

    public List<ThuocTinh> getByLoai(String loai) {
        return switch (loai) {
            case "MAU_SAC" -> new ArrayList<>(mauSacRepo.getAllMauSac());
            case "SIZE" -> new ArrayList<>(kichCoRepo.getAllKichCo());
            case "CHAT_LIEU" -> new ArrayList<>(chatLieuRepo.getAllChatLieu());
            case "THUONG_HIEU" -> new ArrayList<>(thuongHieuRepo.getAllThuongHieu());
            case "KIEU_DANG" -> new ArrayList<>(kieuDangRepo.getAllKieuDang());
            default -> Collections.emptyList();
        };
    }
}
