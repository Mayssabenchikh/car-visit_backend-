package com.carvisit.config;

import com.carvisit.model.Center;
import com.carvisit.repository.CenterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;

import java.util.List;

/**
 * Tunisia Centers Initializer
 * 
 * This component automatically creates centers in Tunisia
 * when the application starts (only if no centers exist).
 * 
 * NOTE: If you prefer to use SQL script instead, comment out @Component below
 * and run the insert-tunisia-centers.sql script manually.
 * 
 * To disable this, comment out the @Component annotation.
 */
// @Component  // Disabled - Use SQL script instead (insert-tunisia-centers.sql)
@Order(1) // Run before DataInitializer
public class TunisiaCentersInitializer implements CommandLineRunner {
    
    @Autowired
    private CenterRepository centerRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if centers already exist
        if (centerRepository.count() > 0) {
            System.out.println("Centers already exist. Skipping Tunisia centers initialization.");
            return;
        }
        
        System.out.println("Initializing Tunisia centers...");
        
        List<Center> tunisiaCenters = List.of(
            // Tunis - Capital
            createCenter("Centre de Contrôle Technique Tunis Centre", 
                        "Avenue Habib Bourguiba", "Tunis", 36.8065, 10.1815),
            
            createCenter("Centre de Contrôle Technique Tunis Nord", 
                        "Zone Industrielle La Charguia", "Tunis", 36.8500, 10.1833),
            
            // Ariana
            createCenter("Centre de Contrôle Technique Ariana", 
                        "Route de Bizerte", "Ariana", 36.8600, 10.1933),
            
            // Sfax
            createCenter("Centre de Contrôle Technique Sfax Centre", 
                        "Route de Gabès", "Sfax", 34.7406, 10.7603),
            
            createCenter("Centre de Contrôle Technique Sfax Nord", 
                        "Zone Industrielle Sidi Abdelhamid", "Sfax", 34.7500, 10.7700),
            
            // Sousse
            createCenter("Centre de Contrôle Technique Sousse", 
                        "Route de Tunis", "Sousse", 35.8254, 10.6360),
            
            // Monastir
            createCenter("Centre de Contrôle Technique Monastir", 
                        "Route de Skanès", "Monastir", 35.7780, 10.8262),
            
            // Bizerte
            createCenter("Centre de Contrôle Technique Bizerte", 
                        "Route de Tunis", "Bizerte", 37.2744, 9.8739),
            
            // Gabès
            createCenter("Centre de Contrôle Technique Gabès", 
                        "Route de Médenine", "Gabès", 33.8815, 10.0983),
            
            // Gafsa
            createCenter("Centre de Contrôle Technique Gafsa", 
                        "Route de Tozeur", "Gafsa", 34.4250, 8.7842),
            
            // Kairouan
            createCenter("Centre de Contrôle Technique Kairouan", 
                        "Route de Sousse", "Kairouan", 35.6711, 10.1006),
            
            // Béja
            createCenter("Centre de Contrôle Technique Béja", 
                        "Route de Tunis", "Béja", 36.7256, 9.1817),
            
            // Jendouba
            createCenter("Centre de Contrôle Technique Jendouba", 
                        "Route de Tabarka", "Jendouba", 36.5011, 8.7803),
            
            // Kasserine
            createCenter("Centre de Contrôle Technique Kasserine", 
                        "Route de Sbeitla", "Kasserine", 35.1676, 8.8365),
            
            // Médenine
            createCenter("Centre de Contrôle Technique Médenine", 
                        "Route de Zarzis", "Médenine", 33.3547, 10.5053),
            
            // Nabeul
            createCenter("Centre de Contrôle Technique Nabeul", 
                        "Route de Hammamet", "Nabeul", 36.4561, 10.7378),
            
            // Kébili
            createCenter("Centre de Contrôle Technique Kébili", 
                        "Route de Douz", "Kébili", 33.7044, 8.9690),
            
            // Tataouine
            createCenter("Centre de Contrôle Technique Tataouine", 
                        "Route de Remada", "Tataouine", 32.9297, 10.4511),
            
            // Tozeur
            createCenter("Centre de Contrôle Technique Tozeur", 
                        "Route de Nefta", "Tozeur", 33.9197, 8.1339),
            
            // Zaghouan
            createCenter("Centre de Contrôle Technique Zaghouan", 
                        "Route de Tunis", "Zaghouan", 36.4028, 10.1428)
        );
        
        centerRepository.saveAll(tunisiaCenters);
        System.out.println("Created " + tunisiaCenters.size() + " centers in Tunisia!");
    }
    
    private Center createCenter(String name, String address, String city, 
                               Double latitude, Double longitude) {
        Center center = new Center();
        center.setName(name);
        center.setAddress(address);
        center.setCity(city);
        center.setLatitude(latitude);
        center.setLongitude(longitude);
        return center;
    }
}

