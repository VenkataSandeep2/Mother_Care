
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.BabyCareTranslation;

@Repository
public interface BabyCareTranslationRepository
        extends JpaRepository<BabyCareTranslation, Long> {

    // Find all translations for a particular article
    List<BabyCareTranslation> findByContent_ContentId(Long contentId);

    // Find translation for an article in a specific language
    Optional<BabyCareTranslation> findByContent_ContentIdAndLanguageCode(
            Long contentId, String languageCode);

    // Find translations by language
    List<BabyCareTranslation> findByLanguageCode(String languageCode);

    // Check whether translation already exists for an article and language
    boolean existsByContent_ContentIdAndLanguageCode(
            Long contentId, String languageCode);

    // Find translations by status
    List<BabyCareTranslation> findByStatus(String status);
}
