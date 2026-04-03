package com.taido.lifedaily.Repository;

import com.taido.lifedaily.Model.BodyWeight;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BodyWeightRepository extends JpaRepository<BodyWeight, Integer> {
    @Query("SELECT b FROM BodyWeight b WHERE b.user.id = ?1 ORDER BY b.date DESC")
    List<BodyWeight> findLatestByUserId(Integer userId, Pageable pageable);
}
