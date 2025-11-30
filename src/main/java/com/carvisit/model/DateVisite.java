package com.carvisit.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "dates_visite")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DateVisite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "center_id", nullable = false)
    private Center center;
    
    @Column(nullable = false)
    private LocalDateTime date;
    
    @OneToMany(mappedBy = "dateVisite", cascade = CascadeType.ALL)
    private List<Appointment> appointments;
}

