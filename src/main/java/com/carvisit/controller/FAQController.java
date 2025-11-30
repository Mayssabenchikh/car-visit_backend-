package com.carvisit.controller;

import com.carvisit.dto.FAQDTO;
import com.carvisit.dto.FAQRequest;
import com.carvisit.service.FAQService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faqs")
@CrossOrigin(origins = "http://localhost:3000")
public class FAQController {

    @Autowired
    private FAQService faqService;

    /**
     * Get all active FAQs (public endpoint)
     */
    @GetMapping("/active")
    public ResponseEntity<List<FAQDTO>> getActiveFAQs() {
        return ResponseEntity.ok(faqService.getActiveFAQs());
    }

    /**
     * Get all FAQs (admin only)
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<FAQDTO>> getAllFAQs() {
        return ResponseEntity.ok(faqService.getAllFAQs());
    }

    /**
     * Get FAQ by ID (admin only)
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FAQDTO> getFAQById(@PathVariable Long id) {
        try {
            FAQDTO faq = faqService.getFAQById(id);
            return ResponseEntity.ok(faq);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Create a new FAQ (admin only)
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FAQDTO> createFAQ(@Valid @RequestBody FAQRequest request) {
        try {
            FAQDTO faq = faqService.createFAQ(request);
            return ResponseEntity.ok(faq);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Update an existing FAQ (admin only)
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FAQDTO> updateFAQ(@PathVariable Long id, @Valid @RequestBody FAQRequest request) {
        try {
            FAQDTO faq = faqService.updateFAQ(id, request);
            return ResponseEntity.ok(faq);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Delete a FAQ (admin only)
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFAQ(@PathVariable Long id) {
        try {
            faqService.deleteFAQ(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}

