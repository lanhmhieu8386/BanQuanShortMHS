package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.SanPhamChiTietRepositoryImpl;
import com.example.assignment_1_sof3012.Repository.SanPhamChiTietRepository;
import com.example.assignment_1_sof3012.Service.SanPhamChiTietService;

import java.util.List;

public class SanPhamChiTietServiceImpl implements SanPhamChiTietService {
    private SanPhamChiTietRepository repo = new SanPhamChiTietRepositoryImpl();

    @Override
    public List<SanPhamChiTiet> getSanPhamChiTietByIdSanPham(Integer idSanPham) {
        return repo.getSanPhamChiTietByIdSanPham(idSanPham);
    }

    @Override
    public void addSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) {
        repo.addSanPhamChiTiet(sanPhamChiTiet);
    }

    @Override
    public SanPhamChiTiet getSanPhamChiTietById(Integer idSanPhamChiTiet) {
        return repo.getSanPhamChiTietById(idSanPhamChiTiet);
    }

    @Override
    public SanPhamChiTiet getByQRCode(String maAoChiTiet) {
        return repo.getByQRCode(maAoChiTiet);
    }

    @Override
    public Integer getIdByMaAoChiTiet(String maAoChiTiet) {
        return repo.getIdByMaAoChiTiet(maAoChiTiet);
    }

    @Override
    public Integer getSanPhamIdByIdSPCT(Integer idSPCT) {
        return repo.getSanPhamIdByIdSPCT(idSPCT);
    }

    @Override
    public List<SanPhamChiTiet> searchSanPhamChiTiet(String keyword) {
        return repo.searchSanPhamChiTiet(keyword);
    }

    @Override
    public List<SanPhamChiTiet> getAllSanPhamChiTiet() {
        return repo.getAllSanPhamChiTiet();
    }

    @Override
    public void updateSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) {
        repo.updateSanPhamChiTiet(sanPhamChiTiet);
    }

    @Override
    public List<SanPhamChiTiet> getSPCTByIdDotGiamGia(Integer idDotGiamGia) {
        return repo.getSPCTByIdDotGiamGia(idDotGiamGia);
    }

    @Override
    public List<SanPhamChiTiet> searchByKhoangGia(Double giaMin, Double giaMax) {
        return repo.searchByKhoangGia(giaMin, giaMax);
    }

    @Override
    public List<SanPhamChiTiet> locTheoSanPham(Integer idTheoSanPham) {
        return repo.locTheoSanPham(idTheoSanPham);
    }

    @Override
    public List<SanPhamChiTiet> locTheoThuongHieu(Integer idThuongHieu) {
        return repo.locTheoThuongHieu(idThuongHieu);
    }

    @Override
    public List<SanPhamChiTiet> locTheoMauSac(Integer idMauSac) {
        return repo.locTheoMauSac(idMauSac);
    }
}
