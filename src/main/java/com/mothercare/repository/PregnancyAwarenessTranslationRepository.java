
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.PregnancyAwarenessContent;
import com.mothercare.entity.PregnancyAwarenessTranslation;

@Repository
public interface PregnancyAwarenessTranslationRepository
        extends JpaRepository<PregnancyAwarenessTranslation, Long> {

    @EntityGraph(attributePaths = {"content"})
    List<PregnancyAwarenessTranslation>
        findByLanguageCodeAndReviewStatusAndContent_StatusOrderByContent_DisplayOrderAsc(
                String languageCode,
                String reviewStatus,
                String contentStatus);

    @EntityGraph(attributePaths = {"content"})
    Optional<PregnancyAwarenessTranslation>
        findByContentAndLanguageCodeAndReviewStatusAndContent_Status(
                PregnancyAwarenessContent content,
                String languageCode,
                String reviewStatus,
                String contentStatus);
}
