package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.KhachHang;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.KhachHangRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.List;

public class KhachHangRepositoImpl implements KhachHangRepository {
    private Session session;

    public KhachHangRepositoImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }


    @Override
    public List<KhachHang> getAllKhachHang() {
        List<KhachHang> lstKhachHang = session.createQuery("from KhachHang where trangThaiXoa = false", KhachHang.class).list();
        return lstKhachHang;
    }

    @Override
    public void addKhachHang(KhachHang khachHang) {
        try {
            session.getTransaction().begin();
            session.persist(khachHang);
            session.flush();
            session.refresh(khachHang);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public KhachHang getKhachHangById(Integer id) {
        return session.find(KhachHang.class, id);
    }

    @Override
    public void updateKhachHang(KhachHang khachHang) {
        try {
            session.getTransaction().begin();
            KhachHang entity = session.find(KhachHang.class, khachHang.getId());
            entity.setHoTen(khachHang.getHoTen());
            entity.setNgaySinh(khachHang.getNgaySinh());
            entity.setSoDienThoai(khachHang.getSoDienThoai());
            entity.setEmail(khachHang.getEmail());
            session.merge(entity);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void deleteKhachHangById(Integer id) {
        try {
            session.getTransaction().begin();
            KhachHang entity = session.find(KhachHang.class, id);
            entity.setTrangThaiXoa(true);
            session.merge(entity);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<KhachHang> searchKhachHang(String key) {
        String hql = "from KhachHang kh where kh.maKhachHang like :key or kh.hoTen like :key or kh.soDienThoai like :key or kh.email like :key";
        Query query = session.createQuery(hql);
        query.setParameter("key", "%" + key + "%");
        return query.getResultList();
    }

    @Override
    public List<KhachHang> getKhachHangByIdPhieuGiamGia(Integer idPhieuGiamGia) {
        String hql = "SELECT khgg.khachHang FROM KhachHangGiamGia khgg WHERE khgg.phieuGiamGia.id = :phieuId";
        return session.createQuery(hql, KhachHang.class)
                .setParameter("phieuId", idPhieuGiamGia)
                .getResultList();
    }
}
