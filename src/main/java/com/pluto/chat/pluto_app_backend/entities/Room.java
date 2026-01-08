package com.pluto.chat.pluto_app_backend.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "rooms")
public class Room {

    @Id
    private String id;

    private String roomId;  // Unique chat room identifier (e.g., "room-123")

    private List<Message> messages = new ArrayList<>();

    // Optional: helper method
    public void addMessage(Message message) {
        this.messages.add(message);
    }
}