package com.carvisit.repository;

import com.carvisit.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.center")
    List<User> findAllWithCenter();
    
    @Query("SELECT u FROM User u LEFT JOIN FETCH u.center WHERE u.email = :email")
    Optional<User> findByEmailWithCenter(String email);
}

