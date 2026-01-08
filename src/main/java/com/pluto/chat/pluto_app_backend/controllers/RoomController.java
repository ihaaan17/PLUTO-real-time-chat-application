package com.pluto.chat.pluto_app_backend.controllers;

import com.pluto.chat.pluto_app_backend.entities.Message;
import com.pluto.chat.pluto_app_backend.entities.Room;
import com.pluto.chat.pluto_app_backend.service.RoomService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomController {

    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    // POST /api/v1/rooms
    // Body: "my-chat-room-123" (raw string)
    @PostMapping
    public ResponseEntity<Room> createRoom(@RequestBody String roomId) {
        // Use the service — it already handles "create if not exists"
        Room room = roomService.createRoom(roomId);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

    // GET /api/v1/rooms/{roomId}
    @GetMapping("/{roomId}")
    public ResponseEntity<Room> getRoom(@PathVariable String roomId) {
        Room room = roomService.getRoomByRoomId(roomId);
        if (room == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(room);
    }

    // GET /api/v1/rooms/{roomId}/messages?page=0&size=20
    @GetMapping("/{roomId}/messages")
    public ResponseEntity<List<Message>> getMessages(
            @PathVariable String roomId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        Room room = roomService.getRoomByRoomId(roomId);
        if (room == null) {
            return ResponseEntity.notFound().build();
        }

        List<Message> messages = room.getMessages();
        if (messages.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList());
        }

        int total = messages.size();

        // Calculate start and end indices for newest-first pagination
        // Page 0 = most recent messages
        int start = Math.max(0, total - (page + 1) * size);
        int end = Math.max(start, total - page * size);

        // If no messages in this page
        if (start >= end) {
            return ResponseEntity.ok(Collections.emptyList());
        }

        List<Message> paginated = messages.subList(start, end);

        // Reverse so newest message appears first in the returned page
        Collections.reverse(paginated);

        return ResponseEntity.ok(paginated);
    }
}