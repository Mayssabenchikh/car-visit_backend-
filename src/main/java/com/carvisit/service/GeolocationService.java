package com.carvisit.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class GeolocationService {
    
    @Value("${geolocation.api.url}")
    private String apiUrl;
    
    @Value("${geolocation.api.user-agent}")
    private String userAgent;
    
    private final WebClient webClient;
    
    public GeolocationService() {
        this.webClient = WebClient.builder()
                .defaultHeader("User-Agent", "CarVisitApp/1.0")
                .build();
    }
    
    public Coordinates getCoordinates(String address, String city) {
        try {
            String query = address + ", " + city;
            String url = apiUrl + "?q=" + java.net.URLEncoder.encode(query, java.nio.charset.StandardCharsets.UTF_8) 
                    + "&format=json&limit=1";
            
            Mono<Map[]> response = webClient.get()
                    .uri(url)
                    .header("User-Agent", userAgent)
                    .retrieve()
                    .bodyToMono(Map[].class);
            
            Map[] results = response.block();
            
            if (results != null && results.length > 0) {
                Map<String, Object> result = results[0];
                String lat = result.get("lat").toString();
                String lon = result.get("lon").toString();
                return new Coordinates(Double.parseDouble(lat), Double.parseDouble(lon));
            }
        } catch (Exception e) {
            System.err.println("Error fetching coordinates: " + e.getMessage());
        }
        
        return null;
    }
    
    public static class Coordinates {
        private final Double latitude;
        private final Double longitude;
        
        public Coordinates(Double latitude, Double longitude) {
            this.latitude = latitude;
            this.longitude = longitude;
        }
        
        public Double getLatitude() {
            return latitude;
        }
        
        public Double getLongitude() {
            return longitude;
        }
    }
}

