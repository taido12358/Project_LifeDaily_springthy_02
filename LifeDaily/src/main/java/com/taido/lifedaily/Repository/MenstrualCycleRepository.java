package com.taido.lifedaily.Repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.taido.lifedaily.Model.MenstrualCycle;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MenstrualCycleRepository extends JpaRepository<MenstrualCycle, Integer> {
    @Query("SELECT m FROM MenstrualCycle m " +
            "WHERE m.user.username = ?1 ORDER BY m.endDate DESC")
    List<MenstrualCycle> findLatestByUserIdAndEndDate(String username, Pageable pageable);
}
