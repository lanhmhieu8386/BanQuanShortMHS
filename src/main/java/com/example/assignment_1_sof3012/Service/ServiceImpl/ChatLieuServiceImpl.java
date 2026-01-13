package com.example.assignment_1_sof3012.Service.ServiceImpl;

import com.example.assignment_1_sof3012.Entity.ChatLieu;
import com.example.assignment_1_sof3012.Repository.ChatLieuRepository;
import com.example.assignment_1_sof3012.Repository.RepositoryImpl.ChatLieuRepositoryImpl;
import com.example.assignment_1_sof3012.Service.ChatLieuService;

import java.util.List;

public class ChatLieuServiceImpl implements ChatLieuService {
    private ChatLieuRepository repo = new ChatLieuRepositoryImpl();

    @Override
    public List<ChatLieu> getAllChatLieu() {
        return repo.getAllChatLieu();
    }

    @Override
    public void addChatLieu(ChatLieu chatLieu) {
        repo.addChatLieu(chatLieu);
    }

    @Override
    public void removeChatLieu(Integer id) {
        repo.removeChatLieu(id);
    }
}
