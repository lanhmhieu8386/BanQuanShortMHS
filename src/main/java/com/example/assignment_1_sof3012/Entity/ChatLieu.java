package com.example.assignment_1_sof3012.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "chat_lieu")
@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
public class ChatLieu implements ThuocTinh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ma_chat_lieu")
    private String maChatLieu;

    @Column(name = "ten_chat_lieu")
    private String tenChatLieu;

    @Column(name = "trang_thai_xoa", insertable = false)
    private Boolean trangThaiXoa;

    @Override
    public String getMa() {
        return maChatLieu;
    }

    @Override
    public String getTen() {
        return tenChatLieu;
    }
}
