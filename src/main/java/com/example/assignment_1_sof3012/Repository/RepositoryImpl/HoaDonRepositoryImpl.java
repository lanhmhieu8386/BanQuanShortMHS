package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.HoaDon;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.HoaDonRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class HoaDonRepositoryImpl implements HoaDonRepository {
    private Session session;

    public HoaDonRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<HoaDon> getAllHoaDon() {
        List<HoaDon> lstHoaDon = session.createQuery("from HoaDon", HoaDon.class).list();
        return lstHoaDon;
    }

    @Override
    public HoaDon getHoaDonById(Integer id) {
        return session.find(HoaDon.class, id);
    }

    @Override
    public List<HoaDon> searchHoaDon(String search) {
        String hql = "from HoaDon hd where hd.maDonHang like :search or hd.khachHang.hoTen like :search or hd.kieu like :search";
        Query query = session.createQuery(hql);
        query.setParameter("search", "%" + search + "%");
        return query.getResultList();
    }

    @Override
    public List<HoaDon> locTheoTrangThai(String trangThai) {
        String hql = "from HoaDon hd where hd.trangThai = :trangThai";
        Query query = session.createQuery(hql);
        query.setParameter("trangThai", trangThai);
        return query.getResultList();
    }

    @Override
    public List<HoaDon> locTheoKhoangNgay(Date begin, Date end) {
        String hql = "FROM HoaDon hd WHERE hd.ngayCapNhat BETWEEN :begin AND :end";
        Query query = session.createQuery(hql, HoaDon.class);
        query.setParameter("begin", begin);
        query.setParameter("end", end);
        return query.getResultList();
    }
}
