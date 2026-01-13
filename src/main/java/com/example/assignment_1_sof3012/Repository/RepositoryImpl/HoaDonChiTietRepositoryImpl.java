package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.HoaDonChiTiet;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.HoaDonChiTietRepository;
import org.hibernate.Session;

import java.util.List;

public class HoaDonChiTietRepositoryImpl implements HoaDonChiTietRepository {
    private Session session;

    public HoaDonChiTietRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<HoaDonChiTiet> getHoaDonChiTietByIdHoaDon(Integer idHoaDon) {
        System.out.println("DEBUG: getHoaDonChiTietByIdHoaDon called with idHoaDon = " + idHoaDon);

        String hql = "from HoaDonChiTiet hdct where hdct.hoaDon.id = :idHoaDon";
        List<HoaDonChiTiet> lstHDCT = session.createQuery(hql, HoaDonChiTiet.class)
                .setParameter("idHoaDon", idHoaDon)
                .getResultList();

        System.out.println("DEBUG: lstHDCT size = " + lstHDCT.size());
        for (HoaDonChiTiet hdct : lstHDCT) {
            String maHDCT = hdct.getMaHoaDonChiTiet();
            String maHoaDon = (hdct.getHoaDon() != null) ? hdct.getHoaDon().getId().toString() : "null";
            System.out.println("DEBUG: HoaDonChiTiet: maHDCT = " + maHDCT + ", idHoaDon = " + maHoaDon);
        }

        return lstHDCT;
    }
}
