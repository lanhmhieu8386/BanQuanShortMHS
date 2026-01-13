package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.NhanVien;
import com.example.assignment_1_sof3012.Entity.VaiTro;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.NhanVienRepository;
import org.hibernate.Session;

import java.util.List;

public class NhanVienRepositoryImpl implements NhanVienRepository {

    private Session session;

    public NhanVienRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }


    @Override
    public NhanVien login(String email, String password) {
        NhanVien entity = null;
        try {
            if (!session.isOpen()) {
                session = HIbernateConfig.getFACTORY().openSession();
            }

            session.beginTransaction();
            entity = session.createQuery("from NhanVien  nv where nv.taiKhoan.email =:email and nv.taiKhoan.matKhau = :password", NhanVien.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .uniqueResult();

            session.getTransaction().commit();

        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }

        return entity;
    }

    @Override
    public List<NhanVien> getAllNhanVien() {
        List<NhanVien> lstNhanVien = session.createQuery("from NhanVien where trangThaiXoa = false", NhanVien.class).getResultList();
        return lstNhanVien;
    }

    @Override
    public NhanVien getNhanVienById(Integer id) {
        return session.find(NhanVien.class, id);
    }

    @Override
    public void addNhanVien(NhanVien nhanVien) {
        try {
            session.getTransaction().begin();
            VaiTro vaiTro = session.find(VaiTro.class, nhanVien.getVaiTro().getId());

            nhanVien.setVaiTro(vaiTro);
            session.persist(nhanVien);
            session.flush();
            session.refresh(nhanVien);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }

    }

    @Override
    public void updateNhanVien(NhanVien nhanVien) {
        try {
            session.getTransaction().begin();

            NhanVien entity = session.find(NhanVien.class, nhanVien.getId());
            entity.setTenNhanVien(nhanVien.getTenNhanVien());
            VaiTro vaiTro = session.find(VaiTro.class, nhanVien.getVaiTro().getId());
            entity.setVaiTro(vaiTro);
            entity.setDiaChi(nhanVien.getDiaChi());
            entity.setNgaySinh(nhanVien.getNgaySinh());
            entity.setSoDienThoai(nhanVien.getSoDienThoai());
            entity.setGioiTinh(nhanVien.getGioiTinh());
            entity.setEmail(nhanVien.getEmail());
            entity.setCanCuocCongDan(nhanVien.getCanCuocCongDan());
            session.update(entity);

            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }

    @Override
    public void deleteNhanVienById(Integer id) {
        try {
            session.getTransaction().begin();
            NhanVien entity = session.find(NhanVien.class, id);
            entity.setTrangThai(false);
            session.merge(entity);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public List<NhanVien> searchNhanVien(String key, Integer idVaiTro) {
        String hql = "from NhanVien nv where " +
                "(nv.tenNhanVien like :key or nv.maNhanVien like :key or nv.soDienThoai like :key or nv.email like :key) " +
                "and nv.vaiTro.id = :idVaiTro and nv.trangThaiXoa = false";

        return session.createQuery(hql, NhanVien.class)
                .setParameter("key", "%" + key + "%")
                .setParameter("idVaiTro", idVaiTro)
                .getResultList();
    }


}
