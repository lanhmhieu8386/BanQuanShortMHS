package com.example.assignment_1_sof3012.Repository;

import com.example.assignment_1_sof3012.Entity.ChatLieu;

import java.util.List;

public interface ChatLieuRepository {
    List<ChatLieu> getAllChatLieu();

    void addChatLieu(ChatLieu chatLieu);

    void removeChatLieu(Integer id);
}
