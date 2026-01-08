package com.pluto.chat.pluto_app_backend.service;

import com.pluto.chat.pluto_app_backend.entities.Message;
import com.pluto.chat.pluto_app_backend.entities.Room;

public interface RoomService {

    Room getRoomByRoomId(String roomId);

    Room createRoom(String roomId);

    Room addMessage(String roomId, Message message);
}