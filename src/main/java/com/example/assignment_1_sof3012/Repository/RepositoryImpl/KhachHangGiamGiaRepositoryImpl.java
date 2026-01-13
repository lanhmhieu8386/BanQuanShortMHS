package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.KhachHangGiamGia;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.KhachHangGiamGiaRepository;
import org.hibernate.Session;

public class KhachHangGiamGiaRepositoryImpl implements KhachHangGiamGiaRepository {
    private Session session;

    public KhachHangGiamGiaRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public void addKhachHangGiamGia(KhachHangGiamGia khachHangGiamGia) {
        try {
            session.getTransaction().begin();
            session.persist(khachHangGiamGia);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
