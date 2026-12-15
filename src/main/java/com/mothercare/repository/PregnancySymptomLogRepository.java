
package com.mothercare.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.PregnancyProfile;
import com.mothercare.entity.PregnancySymptomLog;

@Repository
public interface PregnancySymptomLogRepository extends JpaRepository<PregnancySymptomLog, Long> {

    List<PregnancySymptomLog>
        findByPregnancyProfileOrderByExperiencedOnDesc(
                PregnancyProfile pregnancyProfile
        );
}
