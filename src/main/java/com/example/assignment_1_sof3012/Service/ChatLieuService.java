package com.example.assignment_1_sof3012.Service;

import com.example.assignment_1_sof3012.Entity.ChatLieu;

import java.util.List;

public interface ChatLieuService {

    List<ChatLieu> getAllChatLieu();

    void addChatLieu(ChatLieu chatLieu);

    void removeChatLieu(Integer id);
}
