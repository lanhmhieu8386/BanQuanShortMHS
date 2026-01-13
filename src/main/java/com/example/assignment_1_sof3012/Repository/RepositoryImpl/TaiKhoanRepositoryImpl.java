package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.TaiKhoan;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.TaiKhoanRepository;
import org.hibernate.Session;

public class TaiKhoanRepositoryImpl implements TaiKhoanRepository {
    private Session session;

    public TaiKhoanRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public void addTaiKhoan(TaiKhoan taiKhoan) {
        try {
            session.getTransaction().begin();
            session.persist(taiKhoan);
            session.flush();
            session.refresh(taiKhoan);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
