package com.carvisit.service;

import com.carvisit.model.User;
import com.carvisit.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthHelperService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null) {
            throw new RuntimeException("User not authenticated");
        }
        String email = auth.getName();
        return userRepository.findByEmailWithCenter(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    public Long getCurrentUserId() {
        return getCurrentUser().getId();
    }
}

