package com.carvisit.service;

import com.carvisit.dto.ChatRequest;
import com.carvisit.dto.ChatResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service de chat IA pour répondre aux questions sur les visites de contrôle voiture.
 * Utilise Google Gemini Flash pour générer les réponses.
 */
@Service
public class ChatService {
    
    /**
     * Interface pour abstraire le provider de chat IA
     */
    public interface ChatProvider {
        String getResponse(String userMessage);
    }
    
    private final ChatProvider chatProvider;
    
    @Autowired
    public ChatService(GeminiChatProvider geminiChatProvider) {
        this.chatProvider = geminiChatProvider;
    }
    
    public ChatResponse getChatResponse(ChatRequest request) {
        String response = chatProvider.getResponse(request.getMessage());
        return new ChatResponse(response);
    }
}

