package com.pluto.chat.pluto_app_backend.entities;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Message {

    private String sender;
    private String content;
    private LocalDateTime timestamp;

    // Convenient constructor
    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
        this.timestamp = LocalDateTime.now();
    }
}