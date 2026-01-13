package com.example.assignment_1_sof3012.Repository.RepositoryImpl;

import com.example.assignment_1_sof3012.Entity.ChatLieu;
import com.example.assignment_1_sof3012.HibernateConfig.HIbernateConfig;
import com.example.assignment_1_sof3012.Repository.ChatLieuRepository;
import org.hibernate.Session;

import java.util.List;

public class ChatLieuRepositoryImpl implements ChatLieuRepository {
    private Session session;

    public ChatLieuRepositoryImpl() {
        session = HIbernateConfig.getFACTORY().openSession();
    }

    @Override
    public List<ChatLieu> getAllChatLieu() {
        List<ChatLieu> lstChatLieu = session.createQuery("from ChatLieu where trangThaiXoa = false", ChatLieu.class).list();
        return lstChatLieu;
    }

    @Override
    public void addChatLieu(ChatLieu chatLieu) {
        try {
            session.getTransaction().begin();
            session.persist(chatLieu);
            session.flush();
            session.refresh(chatLieu);
            session.getTransaction().commit();

        } catch (Exception e) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void removeChatLieu(Integer id) {
        try {
            session.getTransaction().begin();
            ChatLieu chatLieu = session.find(ChatLieu.class, id);
            chatLieu.setTrangThaiXoa(true);
            session.merge(chatLieu);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }
    }
}
