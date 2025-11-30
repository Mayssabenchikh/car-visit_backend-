package com.carvisit.service;

import com.carvisit.dto.FAQDTO;
import com.carvisit.dto.FAQRequest;
import com.carvisit.model.FAQ;
import com.carvisit.repository.FAQRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FAQService {

    @Autowired
    private FAQRepository faqRepository;

    /**
     * Get all active FAQs ordered by display order
     */
    public List<FAQDTO> getActiveFAQs() {
        return faqRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get all FAQs (for admin)
     */
    public List<FAQDTO> getAllFAQs() {
        return faqRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Get FAQ by ID
     */
    public FAQDTO getFAQById(Long id) {
        FAQ faq = faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
        return toDTO(faq);
    }

    /**
     * Create a new FAQ
     */
    @Transactional
    public FAQDTO createFAQ(FAQRequest request) {
        FAQ faq = new FAQ();
        faq.setQuestion(request.getQuestion());
        faq.setAnswer(request.getAnswer());
        faq.setDisplayOrder(request.getDisplayOrder() != null ? request.getDisplayOrder() : 0);
        faq.setActive(request.getActive() != null ? request.getActive() : true);
        
        faq = faqRepository.save(faq);
        return toDTO(faq);
    }

    /**
     * Update an existing FAQ
     */
    @Transactional
    public FAQDTO updateFAQ(Long id, FAQRequest request) {
        FAQ faq = faqRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("FAQ not found"));
        
        faq.setQuestion(request.getQuestion());
        faq.setAnswer(request.getAnswer());
        if (request.getDisplayOrder() != null) {
            faq.setDisplayOrder(request.getDisplayOrder());
        }
        if (request.getActive() != null) {
            faq.setActive(request.getActive());
        }
        
        faq = faqRepository.save(faq);
        return toDTO(faq);
    }

    /**
     * Delete a FAQ
     */
    @Transactional
    public void deleteFAQ(Long id) {
        if (!faqRepository.existsById(id)) {
            throw new RuntimeException("FAQ not found");
        }
        faqRepository.deleteById(id);
    }

    /**
     * Convert FAQ entity to DTO
     */
    private FAQDTO toDTO(FAQ faq) {
        FAQDTO dto = new FAQDTO();
        dto.setId(faq.getId());
        dto.setQuestion(faq.getQuestion());
        dto.setAnswer(faq.getAnswer());
        dto.setDisplayOrder(faq.getDisplayOrder());
        dto.setActive(faq.getActive());
        dto.setCreatedAt(faq.getCreatedAt());
        dto.setUpdatedAt(faq.getUpdatedAt());
        return dto;
    }
}

