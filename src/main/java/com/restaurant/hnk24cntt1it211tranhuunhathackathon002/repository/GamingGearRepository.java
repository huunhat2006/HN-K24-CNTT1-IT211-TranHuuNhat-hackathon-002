package com.restaurant.hnk24cntt1it211tranhuunhathackathon002.repository;

import com.restaurant.hnk24cntt1it211tranhuunhathackathon002.entity.GamingGear;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GamingGearRepository extends JpaRepository<GamingGear, Long> {
    @Query("SELECT g FROM GamingGear g WHERE g.deleted = false AND " +
            "(:keyword IS NULL OR g.productName LIKE %:keyword% OR g.serialCode LIKE %:keyword%)")
    List<GamingGear> searchGears(@Param("keyword") String keyword);

    List<GamingGear> findAllByDeletedFalse();
}