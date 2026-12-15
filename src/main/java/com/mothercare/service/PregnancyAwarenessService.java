
package com.mothercare.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mothercare.entity.PregnancyAwarenessContent;
import com.mothercare.entity.PregnancyAwarenessTranslation;
import com.mothercare.repository.PregnancyAwarenessContentRepository;
import com.mothercare.repository.PregnancyAwarenessTranslationRepository;

@Service
@Transactional(readOnly = true)
public class PregnancyAwarenessService {

    private final PregnancyAwarenessContentRepository contentRepository;

    private final PregnancyAwarenessTranslationRepository
            translationRepository;

    public PregnancyAwarenessService(
            PregnancyAwarenessContentRepository contentRepository,
            PregnancyAwarenessTranslationRepository translationRepository) {

        this.contentRepository = contentRepository;
        this.translationRepository = translationRepository;
    }

    // Display approved and published English article cards
    public List<PregnancyAwarenessTranslation> getArticles() {

        return translationRepository
                .findByLanguageCodeAndReviewStatusAndContent_StatusOrderByContent_DisplayOrderAsc(
                        "EN", "APPROVED", "PUBLISHED");
    }

    // Display one approved and published English article
    public PregnancyAwarenessTranslation getArticleDetails(
            Long contentId) {

        PregnancyAwarenessContent content = contentRepository
                .findById(contentId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Pregnancy awareness article not found."));

        return translationRepository
                .findByContentAndLanguageCodeAndReviewStatusAndContent_Status(
                        content, "EN", "APPROVED", "PUBLISHED")
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Published English article not found."));
    }
}
