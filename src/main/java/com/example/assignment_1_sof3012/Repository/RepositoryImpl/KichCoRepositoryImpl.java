package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.KichCo;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.KichCoRepository;
import org.hibernate.Session;

import java.util.List;

public class KichCoRepositoryImpl implements KichCoRepository {
    private Session session;

    public KichCoRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<KichCo> getAllKichCo() {
        List<KichCo> lstKichCo = session.createQuery("from KichCo where trangThaiXoa = false", KichCo.class).list();
        return lstKichCo;
    }

    @Override
    public void addKichCo(KichCo kichCo) {
        try {
            session.getTransaction().begin();
            session.persist(kichCo);
            session.flush();
            session.refresh(kichCo);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
