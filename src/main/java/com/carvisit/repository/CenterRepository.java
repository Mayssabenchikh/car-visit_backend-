package com.carvisit.repository;

import com.carvisit.model.Center;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CenterRepository extends JpaRepository<Center, Long> {
    Optional<Center> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}

