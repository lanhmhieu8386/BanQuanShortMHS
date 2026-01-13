package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.VaiTro;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.VaiTroRepository;
import org.hibernate.Session;

import java.util.List;

public class VaiTroRepositoryImpl implements VaiTroRepository {
    private Session session;

    public VaiTroRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<VaiTro> getAllVaiTro() {
        List<VaiTro> lstVaiTro = session.createQuery("from VaiTro", VaiTro.class).list();
        return lstVaiTro;
    }
}
