package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.*;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.SanPhamChiTietRepository;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.util.List;

public class SanPhamChiTietRepositoryImpl implements SanPhamChiTietRepository {
    private Session session;

    public SanPhamChiTietRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    public static void main(String[] args) {
        System.out.println(new SanPhamChiTietRepositoryImpl().getSanPhamChiTietByIdSanPham(2));
    }

    @Override
    public List<SanPhamChiTiet> getSanPhamChiTietByIdSanPham(Integer idSanPham) {
        String hql = "FROM SanPhamChiTiet spct WHERE spct.sanPham.id = :idSanPham";
        return session.createQuery(hql, SanPhamChiTiet.class).setParameter("idSanPham", idSanPham).list();
    }

    @Override
    public List<SanPhamChiTiet> getAllSanPhamChiTiet() {
        List<SanPhamChiTiet> lstSanPhamCT = session.createQuery("from SanPhamChiTiet", SanPhamChiTiet.class).list();
        return lstSanPhamCT;
    }

    @Override
    public void addSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) {
        try {
            session.getTransaction().begin();
            SanPham sanPham = session.find(SanPham.class, sanPhamChiTiet.getSanPham().getId());
            sanPhamChiTiet.setSanPham(sanPham);

            MauSac mauSac = session.find(MauSac.class, sanPhamChiTiet.getMauSac().getId());
            sanPhamChiTiet.setMauSac(mauSac);

            KichCo kichCo = session.find(KichCo.class, sanPhamChiTiet.getKichCo().getId());
            sanPhamChiTiet.setKichCo(kichCo);

            KieuDang kieuDang = session.find(KieuDang.class, sanPhamChiTiet.getKieuDang().getId());
            sanPhamChiTiet.setKieuDang(kieuDang);

            session.persist(sanPhamChiTiet);
            session.flush();
            session.refresh(sanPhamChiTiet);
            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();

        }
    }

    @Override
    public void updateSanPhamChiTiet(SanPhamChiTiet sanPhamChiTiet) {
        try {
            session.getTransaction().begin();

            // Lấy các thực thể liên quan từ DB
            SanPham sanPham = session.find(SanPham.class, sanPhamChiTiet.getSanPham().getId());
            sanPhamChiTiet.setSanPham(sanPham);

            MauSac mauSac = session.find(MauSac.class, sanPhamChiTiet.getMauSac().getId());
            sanPhamChiTiet.setMauSac(mauSac);

            KichCo kichCo = session.find(KichCo.class, sanPhamChiTiet.getKichCo().getId());
            sanPhamChiTiet.setKichCo(kichCo);

            KieuDang kieuDang = session.find(KieuDang.class, sanPhamChiTiet.getKieuDang().getId());
            sanPhamChiTiet.setKieuDang(kieuDang);

            // Cập nhật SPCT
            session.merge(sanPhamChiTiet); // merge dùng cho update
            session.flush();
            session.refresh(sanPhamChiTiet);

            session.getTransaction().commit();
        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public SanPhamChiTiet getSanPhamChiTietById(Integer idSanPhamChiTiet) {
        return session.find(SanPhamChiTiet.class, idSanPhamChiTiet);
    }

    @Override
    public SanPhamChiTiet getByQRCode(String maAoChiTiet) {
        return session.get(SanPhamChiTiet.class, maAoChiTiet);
    }

    @Override
    public Integer getIdByMaAoChiTiet(String maAoChiTiet) {
        Integer idSPCT = null;
        try {
            String hql = "FROM SanPhamChiTiet sp WHERE sp.maAoChiTiet = :maAoChiTiet";
            SanPhamChiTiet spct = session.createQuery(hql, SanPhamChiTiet.class)
                    .setParameter("maAoChiTiet", maAoChiTiet)
                    .uniqueResult();
            if (spct != null) {
                idSPCT = spct.getId();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return idSPCT;
    }

    @Override
    public Integer getSanPhamIdByIdSPCT(Integer idSPCT) {
        Integer idSanPham = null;
        try {
            String hql = "SELECT sp.sanPham.id FROM SanPhamChiTiet sp WHERE sp.id = :idSPCT";
            idSanPham = session.createQuery(hql, Integer.class)
                    .setParameter("idSPCT", idSPCT)
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return idSanPham;
    }

    @Override
    public List<SanPhamChiTiet> searchSanPhamChiTiet(String keyword) {
        String hql = "from SanPhamChiTiet spct where spct.maAoChiTiet like :keyword or spct.kieuDang.tenKieuDang like :keyword or spct.kichCo.tenKichCo like :keyword or spct.mauSac.tenMau like :keyword";
        Query query = session.createQuery(hql);
        query.setParameter("keyword", "%" + keyword + "%");
        return query.getResultList();
    }

    @Override
    public List<SanPhamChiTiet> getSPCTByIdDotGiamGia(Integer idDotGiamGia) {
        String hql = "select spct.sanPhamChiTiet from DotGiamGiaSPCT spct where spct.dotGiamGia.id = :idDotGiamGia";
        return session.createQuery(hql, SanPhamChiTiet.class)
                .setParameter("idDotGiamGia", idDotGiamGia)
                .getResultList();
    }

    @Override
    public List<SanPhamChiTiet> searchByKhoangGia(Double giaMin, Double giaMax) {
        String hql = "from SanPhamChiTiet spct where spct.gia between :giaMin and :giaMax";
        Query query = session.createQuery(hql);
        query.setParameter("giaMin", giaMin);
        query.setParameter("giaMax", giaMax);
        return query.getResultList();
    }

    @Override
    public List<SanPhamChiTiet> locTheoSanPham(Integer idTheoSanPham) {
        String hql = "from SanPhamChiTiet spct where spct.sanPham.id = :idTheoSanPham";
        Query query = session.createQuery(hql);
        query.setParameter("idTheoSanPham", idTheoSanPham);
        return query.getResultList();
    }

    @Override
    public List<SanPhamChiTiet> locTheoThuongHieu(Integer idThuongHieu) {
        String hql = "from SanPhamChiTiet spct where spct.sanPham.thuongHieu.id = :idThuongHieu";
        Query query = session.createQuery(hql);
        query.setParameter("idThuongHieu", idThuongHieu);
        return query.getResultList();
    }

    @Override
    public List<SanPhamChiTiet> locTheoMauSac(Integer idMauSac) {
        String hql = "from SanPhamChiTiet spct where spct.mauSac.id = :idMauSac";
        Query query = session.createQuery(hql);
        query.setParameter("idMauSac", idMauSac);
        return query.getResultList();
    }


}
