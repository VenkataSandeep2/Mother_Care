
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.PregnancyAwarenessContent;

@Repository
public interface PregnancyAwarenessContentRepository
        extends JpaRepository<PregnancyAwarenessContent, Long> {

    List<PregnancyAwarenessContent>
        findByStatusOrderByDisplayOrderAsc(String status);

    Optional<PregnancyAwarenessContent>
        findByContentKey(String contentKey);

    boolean existsByContentKey(String contentKey);
}
