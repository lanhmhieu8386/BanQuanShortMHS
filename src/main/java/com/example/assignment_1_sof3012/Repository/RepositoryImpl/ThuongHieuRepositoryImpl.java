package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.ThuongHieu;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.ThuongHieuRepository;
import org.hibernate.Session;

import java.util.List;

public class ThuongHieuRepositoryImpl implements ThuongHieuRepository {
    private Session session;

    public ThuongHieuRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<ThuongHieu> getAllThuongHieu() {
        List<ThuongHieu> lstThuongHieu = session.createQuery("from ThuongHieu where trangThaiXoa = false", ThuongHieu.class).list();
        return lstThuongHieu;
    }

    @Override
    public void addThuongHieu(ThuongHieu thuongHieu) {
        try {
            session.getTransaction().begin();
            session.persist(thuongHieu);
            session.flush();
            session.refresh(thuongHieu);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
