package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.ChatLieu;
import com.example.assignment_1_sof3012.Entity.DanhMuc;
import com.example.assignment_1_sof3012.Entity.SanPham;
import com.example.assignment_1_sof3012.Entity.ThuongHieu;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.SanPhamRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.List;

public class SanPhamRepositoryImpl implements SanPhamRepository {
    private Session session;

    public SanPhamRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }


    @Override
    public List<SanPham> getAllSanPham() {
        List<SanPham> lstSanPham = session.createQuery("from SanPham where trangThaiXoa = false", SanPham.class).list();
        return lstSanPham;
    }

    @Override
    public SanPham getSanPhamById(Integer id) {
        return session.find(SanPham.class, id);
    }

    @Override
    public void addSanPham(SanPham sanPham) {
        try {
            session.getTransaction().begin();
            DanhMuc danhMuc = session.find(DanhMuc.class, sanPham.getDanhMuc().getId());
            ThuongHieu thuongHieu = session.find(ThuongHieu.class, sanPham.getThuongHieu().getId());
            ChatLieu chatLieu = session.find(ChatLieu.class, sanPham.getChatLieu().getId());
            sanPham.setDanhMuc(danhMuc);
            sanPham.setThuongHieu(thuongHieu);
            sanPham.setChatLieu(chatLieu);
            session.persist(sanPham);
            session.flush(); // đẩy insert xuống DB
            session.refresh(sanPham); // đọc lại giá trị mới sau trigger
            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public void updateSanPham(SanPham sanPham) {
        try {
            session.getTransaction().begin();
            SanPham entity = session.find(SanPham.class, sanPham.getId());
            DanhMuc danhMuc = session.find(DanhMuc.class, sanPham.getDanhMuc().getId());
            ThuongHieu thuongHieu = session.find(ThuongHieu.class, sanPham.getThuongHieu().getId());
            ChatLieu chatLieu = session.find(ChatLieu.class, sanPham.getChatLieu().getId());
            entity.setDanhMuc(danhMuc);
            entity.setThuongHieu(thuongHieu);
            entity.setChatLieu(chatLieu);
            session.merge(entity);
            session.flush(); // đẩy insert xuống DB
            session.refresh(entity); // đọc lại giá trị mới sau trigger
            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public void deleteSanPham(Integer id) {
        try {
            session.beginTransaction();

            SanPham sp = session.find(SanPham.class, id);
            if (sp != null) {
                sp.setTrangThaiXoa(true);   // hoặc 0
                session.merge(sp);        // update chứ không phải remove
            }

            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public List<SanPham> searchSanPham(String keyword) {
        String hql = "from SanPham sp where (sp.maSanPham like :keyword or sp.tenSanPham like :keyword or sp.danhMuc.tenDanhMuc like :keyword or sp.thuongHieu.tenThuongHieu like :keyword or sp.chatLieu.tenChatLieu like :keyword) and sp.trangThaiXoa = false";
        Query query = session.createQuery(hql);
        query.setParameter("keyword", "%" + keyword + "%");
        return query.getResultList();
    }

    @Override
    public List<SanPham> locTheoDanhmuc(Integer idDanhMuc) {
        String hql = "from SanPham sp where sp.danhMuc.id = :idDanhMuc and sp.trangThaiXoa = false";
        Query query = session.createQuery(hql);
        query.setParameter("idDanhMuc", idDanhMuc);
        return query.getResultList();
    }


}
