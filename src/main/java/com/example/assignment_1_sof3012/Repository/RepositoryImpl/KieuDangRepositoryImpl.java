package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.KieuDang;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.KieuDangRepository;
import org.hibernate.Session;

import java.util.List;

public class KieuDangRepositoryImpl implements KieuDangRepository {
    private Session session;

    public KieuDangRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<KieuDang> getAllKieuDang() {
        List<KieuDang> lstKieuDang = session.createQuery("from KieuDang where trangThaiXoa = false", KieuDang.class).list();
        return lstKieuDang;
    }

    @Override
    public void addKieuDang(KieuDang kieuDang) {
        try {
            session.getTransaction().begin();
            session.persist(kieuDang);
            session.flush();
            session.refresh(kieuDang);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
