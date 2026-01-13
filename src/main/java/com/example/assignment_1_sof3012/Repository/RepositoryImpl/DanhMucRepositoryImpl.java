package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.DanhMuc;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.DanhMucRepository;
import org.hibernate.Session;

import java.util.List;

public class DanhMucRepositoryImpl implements DanhMucRepository {
    private Session session;

    public DanhMucRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }


    @Override
    public List<DanhMuc> getAllDanhMuc() {
        List<DanhMuc> lstDanhMuc = session.createQuery("from DanhMuc where trangThaiXoa = false", DanhMuc.class).list();
        return lstDanhMuc;
    }

    @Override
    public DanhMuc getDanhMucById(Integer id) {
        return session.find(DanhMuc.class, id);
    }

    @Override
    public void addDanhMuc(DanhMuc danhMuc) {
        try {
            session.getTransaction().begin();
            session.persist(danhMuc);
            session.flush();
            session.refresh(danhMuc);
            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public void updateDanhmuc(DanhMuc danhMuc) {
        try {
            session.getTransaction().begin();
            session.merge(danhMuc);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public void removeDanhMuc(Integer id) {
        try {
            session.getTransaction().begin();
            DanhMuc danhMuc = session.find(DanhMuc.class, id);
            if (danhMuc != null) {
                danhMuc.setTrangThaiXoa(true);
                session.merge(danhMuc);
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}
