package com.carvisit.service;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;

/**
 * Provider pour Google Gemini Flash API
 * Utilise l'API REST directement car c'est la méthode la plus simple et fiable
 */
@Component
public class GeminiChatProvider implements ChatService.ChatProvider {
    
    private final WebClient webClient;
    private final String apiKey;
    private final String model;
    
    public GeminiChatProvider(
            @Value("${gemini.api.key}") String apiKey,
            @Value("${gemini.model:gemini-1.5-flash}") String model) {
        this.apiKey = apiKey;
        this.model = model;
        this.webClient = WebClient.builder()
                .baseUrl("https://generativelanguage.googleapis.com/v1beta")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }
    
    @Override
    public String getResponse(String userMessage) {
        try {
            // Construire le prompt avec l'instruction système intégrée
            String fullPrompt = "Tu es un assistant IA spécialisé dans les visites de contrôle technique automobile. " +
                    "Tu réponds aux questions des utilisateurs de manière claire, précise et professionnelle. " +
                    "Tu peux aider avec les informations sur les visites de contrôle, les documents nécessaires, " +
                    "les tarifs, les procédures, et tout ce qui concerne le contrôle technique des véhicules. " +
                    "Réponds toujours en français.\n\n" +
                    "Question de l'utilisateur: " + userMessage;
            
            GeminiRequest request = new GeminiRequest();
            
            // User message avec prompt intégré
            ContentPart userPart = new ContentPart();
            userPart.setText(fullPrompt);
            Content content = new Content();
            content.setParts(List.of(userPart));
            request.setContents(List.of(content));
            
            String url = String.format("/models/%s:generateContent?key=%s", model, apiKey);
            
            System.out.println("=== APPEL API GEMINI ===");
            System.out.println("URL: " + url);
            System.out.println("Modèle: " + model);
            System.out.println("Message utilisateur: " + userMessage);
            
            GeminiResponse response = webClient.post()
                    .uri(url)
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .doOnError(error -> {
                        System.err.println("=== ERREUR API GEMINI ===");
                        System.err.println("Message: " + error.getMessage());
                        if (error instanceof WebClientResponseException) {
                            WebClientResponseException wcre = (WebClientResponseException) error;
                            System.err.println("Status Code: " + wcre.getStatusCode());
                            System.err.println("Response Body: " + wcre.getResponseBodyAsString());
                            System.err.println("Headers: " + wcre.getHeaders());
                        }
                        error.printStackTrace();
                    })
                    .block();
            
            if (response != null && 
                response.getCandidates() != null && 
                !response.getCandidates().isEmpty() &&
                response.getCandidates().get(0).getContent() != null &&
                response.getCandidates().get(0).getContent().getParts() != null &&
                !response.getCandidates().get(0).getContent().getParts().isEmpty()) {
                
                String text = response.getCandidates().get(0).getContent().getParts().get(0).getText();
                System.out.println("Réponse reçue avec succès");
                return text;
            }
            
            System.err.println("Réponse invalide ou vide de l'API Gemini");
            return "Désolé, je n'ai pas pu générer de réponse. Veuillez réessayer.";
            
        } catch (WebClientResponseException e) {
            System.err.println("Erreur WebClient lors de l'appel à l'API Gemini:");
            System.err.println("Status: " + e.getStatusCode());
            System.err.println("Message: " + e.getMessage());
            System.err.println("Response Body: " + e.getResponseBodyAsString());
            e.printStackTrace();
            return "Une erreur s'est produite lors de la communication avec l'IA. Veuillez réessayer plus tard.";
        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel à l'API Gemini: " + e.getMessage());
            System.err.println("Type d'erreur: " + e.getClass().getName());
            e.printStackTrace();
            return "Une erreur s'est produite lors de la communication avec l'IA. Veuillez réessayer plus tard.";
        }
    }
    
    // DTOs pour la requête Gemini
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GeminiRequest {
        private List<Content> contents;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Content {
        private List<ContentPart> parts;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class ContentPart {
        private String text;
    }
    
    // DTOs pour la réponse Gemini
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class GeminiResponse {
        private List<Candidate> candidates;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    private static class Candidate {
        private Content content;
    }
}
