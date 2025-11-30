package com.carvisit.config;

import com.carvisit.model.Center;
import com.carvisit.model.DateVisite;
import com.carvisit.repository.CenterRepository;
import com.carvisit.repository.DateVisiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Initializer
 * 
 * This component automatically creates sample slots for all centers
 * when the application starts (only if no slots exist).
 * 
 * To disable this, comment out the @Component annotation or remove this file.
 */
@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private CenterRepository centerRepository;
    
    @Autowired
    private DateVisiteRepository dateVisiteRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Check if slots already exist
        if (dateVisiteRepository.count() > 0) {
            System.out.println("Slots already exist. Skipping data initialization.");
            return;
        }
        
        List<Center> centers = centerRepository.findAll();
        if (centers.isEmpty()) {
            System.out.println("No centers found. Please create centers first.");
            return;
        }
        
        System.out.println("Initializing slots for " + centers.size() + " center(s)...");
        
        // Generate slots for the next 2 weeks (Monday to Friday)
        LocalDate startDate = getNextMonday();
        int weeksToGenerate = 2;
        
        for (Center center : centers) {
            List<DateVisite> slots = generateSlotsForCenter(center, startDate, weeksToGenerate);
            dateVisiteRepository.saveAll(slots);
            System.out.println("Created " + slots.size() + " slots for center: " + center.getName());
        }
        
        System.out.println("Data initialization completed!");
    }
    
    /**
     * Get the next Monday date
     */
    private LocalDate getNextMonday() {
        LocalDate today = LocalDate.now();
        int daysUntilMonday = DayOfWeek.MONDAY.getValue() - today.getDayOfWeek().getValue();
        if (daysUntilMonday <= 0) {
            daysUntilMonday += 7; // Next week's Monday
        }
        return today.plusDays(daysUntilMonday);
    }
    
    /**
     * Generate slots for a center
     * @param center The center
     * @param startDate Starting date (should be a Monday)
     * @param weeks Number of weeks to generate
     * @return List of DateVisite slots
     */
    private List<DateVisite> generateSlotsForCenter(Center center, LocalDate startDate, int weeks) {
        List<DateVisite> slots = new ArrayList<>();
        
        // Morning slots: 9:00 - 11:30 (every 30 minutes)
        List<LocalTime> morningSlots = List.of(
            LocalTime.of(9, 0),
            LocalTime.of(9, 30),
            LocalTime.of(10, 0),
            LocalTime.of(10, 30),
            LocalTime.of(11, 0),
            LocalTime.of(11, 30)
        );
        
        // Afternoon slots: 14:00 - 16:30 (every 30 minutes)
        List<LocalTime> afternoonSlots = List.of(
            LocalTime.of(14, 0),
            LocalTime.of(14, 30),
            LocalTime.of(15, 0),
            LocalTime.of(15, 30),
            LocalTime.of(16, 0),
            LocalTime.of(16, 30)
        );
        
        // Generate slots for each week
        for (int week = 0; week < weeks; week++) {
            LocalDate weekStart = startDate.plusWeeks(week);
            
            // Monday to Friday (5 days)
            for (int day = 0; day < 5; day++) {
                LocalDate currentDate = weekStart.plusDays(day);
                
                // Add morning slots
                for (LocalTime time : morningSlots) {
                    DateVisite slot = new DateVisite();
                    slot.setCenter(center);
                    slot.setDate(LocalDateTime.of(currentDate, time));
                    slots.add(slot);
                }
                
                // Add afternoon slots
                for (LocalTime time : afternoonSlots) {
                    DateVisite slot = new DateVisite();
                    slot.setCenter(center);
                    slot.setDate(LocalDateTime.of(currentDate, time));
                    slots.add(slot);
                }
            }
        }
        
        return slots;
    }
}

