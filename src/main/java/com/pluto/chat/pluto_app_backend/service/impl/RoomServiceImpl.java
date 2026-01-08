package com.pluto.chat.pluto_app_backend.service.impl;
import com.pluto.chat.pluto_app_backend.entities.Message;
import com.pluto.chat.pluto_app_backend.entities.Room;
import com.pluto.chat.pluto_app_backend.repository.RoomRepository;
import org.springframework.stereotype.Service;
import com.pluto.chat.pluto_app_backend.service.RoomService;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    public RoomServiceImpl(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public Room getRoomByRoomId(String roomId) {
        return roomRepository.findByRoomId(roomId).orElse(null);
    }

    @Override
    public Room createRoom(String roomId) {
        return roomRepository.findByRoomId(roomId)
                .orElseGet(() -> {
                    Room newRoom = new Room();
                    newRoom.setRoomId(roomId);
                    return roomRepository.save(newRoom);
                });
    }

    @Override
    public Room addMessage(String roomId, Message message) {
        Room room = roomRepository.findByRoomId(roomId)
                .orElseGet(() -> {
                    Room newRoom = new Room();
                    newRoom.setRoomId(roomId);
                    return newRoom;  // will be saved below
                });

        room.getMessages().add(message);
        return roomRepository.save(room);
    }
}