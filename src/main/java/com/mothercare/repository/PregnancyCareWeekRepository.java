
package com.mothercare.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mothercare.entity.PregnancyCareWeek;

@Repository
public interface PregnancyCareWeekRepository extends JpaRepository<PregnancyCareWeek, Long> 
{

    Optional<PregnancyCareWeek>findByWeekNumberAndPublishedTrue(Integer weekNumber);
    Optional<PregnancyCareWeek> findByWeekNumber(Integer weekNumber);

    List<PregnancyCareWeek> findByPublishedTrueOrderByWeekNumberAsc();
    boolean existsByWeekNumber(Integer weekNumber);
}
