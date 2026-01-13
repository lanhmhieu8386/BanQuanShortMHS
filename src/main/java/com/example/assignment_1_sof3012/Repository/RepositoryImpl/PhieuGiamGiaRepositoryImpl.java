package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.Entity.KhachHangGiamGia;
import com.example.assignment_1_sof3012.Entity.PhieuGiamGia;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.PhieuGiamGiaRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class PhieuGiamGiaRepositoryImpl implements PhieuGiamGiaRepository {
    private Session session;

    public PhieuGiamGiaRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<PhieuGiamGia> getAllPhieuGiamGia() {
        List<PhieuGiamGia> lstPhieuGiamGia = session.createQuery("from PhieuGiamGia", PhieuGiamGia.class).list();
        return lstPhieuGiamGia;
    }

    @Override
    public void addPhieuGiamGia(PhieuGiamGia phieuGiamGia, List<KhachHang> selectedKhachHang) {
        try {
            session.getTransaction().begin();

            // 1️⃣ Insert phiếu giảm giá
            session.persist(phieuGiamGia);
            session.flush();   // đảm bảo ID được sinh
            session.refresh(phieuGiamGia);

            // 2️⃣ Nếu phiếu Riêng tư, insert khách hàng giảm giá
            if ("Riêng tư".equals(phieuGiamGia.getPhuongThucGiamGia())
                    && selectedKhachHang != null) {
                for (KhachHang kh : selectedKhachHang) {
                    KhachHangGiamGia khgg = new KhachHangGiamGia();
                    khgg.setPhieuGiamGia(phieuGiamGia); // gán phiếu vừa insert
                    khgg.setKhachHang(kh);               // gán khách
                    khgg.setThoiDiemGiamGia(new Date());
                    khgg.setTaoBoi("admin");

                    session.persist(khgg); // insert khách hàng giảm giá
                }
            }

            session.getTransaction().commit(); // commit cả phiếu + khách

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }


    @Override
    public PhieuGiamGia getPhieuGiamGiaById(Integer id) {
        return session.find(PhieuGiamGia.class, id);
    }

    @Override
    public void updatePhieuGiamGia(PhieuGiamGia phieuGiamGia, List<Integer> selectedKhachHang) {
        try {
            session.getTransaction().begin();

            session.merge(phieuGiamGia);

            // 2️⃣ Xóa toàn bộ KHGG cũ của phiếu này
            String deleteHql = "DELETE FROM KhachHangGiamGia khgg WHERE khgg.phieuGiamGia.id = :id";
            session.createQuery(deleteHql)
                    .setParameter("id", phieuGiamGia.getId())
                    .executeUpdate();

            // 3️⃣ Nếu phiếu là Riêng tư → Insert lại khách mới
            if ("Riêng tư".equals(phieuGiamGia.getPhuongThucGiamGia()) && selectedKhachHang != null) {
                for (Integer khId : selectedKhachHang) {
                    KhachHang kh = session.find(KhachHang.class, khId);

                    KhachHangGiamGia khgg = new KhachHangGiamGia();
                    khgg.setPhieuGiamGia(phieuGiamGia);
                    khgg.setKhachHang(kh);
                    khgg.setThoiDiemGiamGia(new Date());
                    khgg.setTaoBoi("admin");

                    session.persist(khgg);
                }
            }

            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<PhieuGiamGia> searchPhieuGiamGia(String keyword) {
        String hql = "from PhieuGiamGia pgg where pgg.maGiamGia like :keyword or pgg.tenGiamGia like :keyword";
        Query query = session.createQuery(hql);
        query.setParameter("keyword", "%" + keyword + "%");
        return query.getResultList();
    }

    @Override
    public List<PhieuGiamGia> getByKieuGiamGia(String kieuGiamGia) {
        String hql = "from PhieuGiamGia pgg where pgg.phuongThucGiamGia = :kieuGiamGia";
        Query query = session.createQuery(hql);
        query.setParameter("kieuGiamGia", kieuGiamGia);
        return query.getResultList();
    }
}
