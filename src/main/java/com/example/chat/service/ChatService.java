package com.example.chat.service;

import com.example.chat.model.ChatMessage;
import com.example.chat.model.MessageStatus;
import com.example.chat.repository.ChatMessageRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final ChatMessageRepository repository;

    public ChatService(ChatMessageRepository repository) {
        this.repository = repository;
    }

    public ChatMessage saveMessage(ChatMessage payload) {
        payload.setTimestamp(LocalDateTime.now());
        payload.setStatus(MessageStatus.SENT);
        return repository.save(payload);
    }

    public List<ChatMessage> getAllMessages() {
        return repository.findAll();
    }
}
