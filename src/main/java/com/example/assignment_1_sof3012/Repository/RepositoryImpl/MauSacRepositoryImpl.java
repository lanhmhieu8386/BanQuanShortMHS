package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.MauSac;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.MauSacRepository;
import org.hibernate.Session;

import java.util.List;

public class MauSacRepositoryImpl implements MauSacRepository {
    private Session session;

    public MauSacRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<MauSac> getAllMauSac() {
        List<MauSac> lstMauSac = session.createQuery("from MauSac where trangThaiXoa = false", MauSac.class).list();
        return lstMauSac;
    }

    @Override
    public void addMauSac(MauSac mauSac) {
        try {
            session.getTransaction().begin();
            session.persist(mauSac);
            session.flush();
            session.refresh(mauSac);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
