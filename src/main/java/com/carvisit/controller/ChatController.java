package com.carvisit.controller;

import com.carvisit.dto.ChatRequest;
import com.carvisit.dto.ChatResponse;
import com.carvisit.service.ChatService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {
    
    @Autowired
    private ChatService chatService;
    
    @PostMapping
    public ResponseEntity<ChatResponse> chat(@Valid @RequestBody ChatRequest request) {
        System.out.println("=== CHAT CONTROLLER ===");
        System.out.println("Message reçu: " + request.getMessage());
        try {
        ChatResponse response = chatService.getChatResponse(request);
            System.out.println("Réponse générée avec succès");
        return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.err.println("Erreur dans ChatController: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}

