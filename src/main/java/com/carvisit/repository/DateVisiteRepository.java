package com.carvisit.repository;

import com.carvisit.model.DateVisite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DateVisiteRepository extends JpaRepository<DateVisite, Long> {
    List<DateVisite> findByCenterId(Long centerId);
}

