package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.DotGiamGia;
import com.example.assignment_1_sof3012.Entity.DotGiamGiaSPCT;
import com.example.assignment_1_sof3012.Entity.SanPhamChiTiet;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.DotGiamGiaRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DotGiamGiaRepositoryImpl implements DotGiamGiaRepository {
    private Session session;

    public DotGiamGiaRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<DotGiamGia> getAllDotGiamGia() {
        List<DotGiamGia> lstDotGiamGia = session.createQuery("from DotGiamGia", DotGiamGia.class).list();
        return lstDotGiamGia;
    }

    @Override
    public DotGiamGia getDotGiamGiaById(Integer id) {
        return session.find(DotGiamGia.class, id);
    }

    @Override
    public void addDotGiamGia(DotGiamGia dotGiamGia, List<SanPhamChiTiet> selectedSanPhamChiTiet) {
        try {
            session.getTransaction().begin();
            session.persist(dotGiamGia);
            session.flush();
            session.refresh(dotGiamGia);

            for (SanPhamChiTiet s : selectedSanPhamChiTiet) {
                DotGiamGiaSPCT dgg = new DotGiamGiaSPCT();
                dgg.setDotGiamGia(dotGiamGia);
                dgg.setSanPhamChiTiet(s);
                dgg.setGiaCu(s.getGia());
                // Tính giá mới theo % hoặc số tiền nếu muốn
                BigDecimal tyLeGiam = new BigDecimal("0.9"); // giảm 10%
                BigDecimal giaMoi = s.getGia().multiply(tyLeGiam);
                dgg.setGiaMoi(giaMoi);

                BigDecimal giamGia = s.getGia().subtract(giaMoi);
                dgg.setGiamGia(giamGia);
                dgg.setNgayBatDau(dotGiamGia.getNgayBatDau());
                dgg.setNgayKetThuc(dotGiamGia.getNgayKetThuc());
                dgg.setNguoiTao("admin");
                dgg.setTrangThai("Đang áp dụng");

                session.persist(dgg);
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void updateDotGiamGia(DotGiamGia dotGiamGia, List<Integer> selectedSanPhamChiTiet) {
        try {
            session.getTransaction().begin();

            session.merge(dotGiamGia);

            // Xóa SPCT cũ
            String deleteHql = "DELETE FROM DotGiamGiaSPCT dggsp WHERE dggsp.dotGiamGia.id = :idDotGiamGia";
            session.createQuery(deleteHql)
                    .setParameter("idDotGiamGia", dotGiamGia.getId())
                    .executeUpdate();

            // Lấy danh sách SPCT từ id
            List<SanPhamChiTiet> lstSPCT = new ArrayList<>();
            for (Integer id : selectedSanPhamChiTiet) {
                SanPhamChiTiet spct = session.find(SanPhamChiTiet.class, id);
                lstSPCT.add(spct);
            }

            // Thêm lại DotGiamGiaSPCT
            for (SanPhamChiTiet s : lstSPCT) {
                DotGiamGiaSPCT dgg = new DotGiamGiaSPCT();
                dgg.setDotGiamGia(dotGiamGia);
                dgg.setSanPhamChiTiet(s);
                dgg.setGiaCu(s.getGia());

                BigDecimal giaMoi;
                if ("Phần trăm".equals(dotGiamGia.getLoaiGiamGia())) {
                    giaMoi = s.getGia().subtract(s.getGia().multiply(dotGiamGia.getSoTienGiam())
                            .divide(BigDecimal.valueOf(100)));
                } else {
                    giaMoi = s.getGia().subtract(dotGiamGia.getSoTienGiam());
                }
                dgg.setGiaMoi(giaMoi);
                dgg.setGiamGia(s.getGia().subtract(giaMoi));
                dgg.setNgayBatDau(dotGiamGia.getNgayBatDau());
                dgg.setNgayKetThuc(dotGiamGia.getNgayKetThuc());
                dgg.setNguoiTao("admin");
                dgg.setTrangThai("Đang áp dụng");

                session.persist(dgg);
            }

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void deleteDotGiamGiaById(Integer id) {
        try {
            session.getTransaction().begin();
            DotGiamGia dgg = session.find(DotGiamGia.class, id);
            dgg.setTrangThai("Đã kết thúc");
            session.merge(dgg);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<DotGiamGia> searchDotGiamGia(String search) {
        String hql = "from DotGiamGia dgg where dgg.maDotGiamGia like :search or dgg.tenDotGiamGia like :search or dgg.moTa like :search or dgg.loaiGiamGia like :search";
        Query query = session.createQuery(hql);
        query.setParameter("search", "%" + search + "%");
        return query.getResultList();
    }

    @Override
    public List<DotGiamGia> locTheoTrangThai(String trangThai) {
        String hql = "from DotGiamGia dgg where dgg.trangThai = :trangThai";
        Query query = session.createQuery(hql);
        query.setParameter("trangThai", trangThai);
        return query.getResultList();
    }
}
