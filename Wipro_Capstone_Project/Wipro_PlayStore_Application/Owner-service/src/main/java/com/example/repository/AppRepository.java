package com.example.repository;


import com.example.entity.App;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppRepository extends JpaRepository<App, Long> {
    List<App> findByOwnerId(Long ownerId);
    List<App> findByVisibleTrue();
    List<App> findByNameContainingIgnoreCaseAndVisibleTrue(String name);
    List<App> findByCategoriesContainingAndVisibleTrue(String category);
    
    @Query("SELECT a FROM App a WHERE a.rating >= :minRating AND a.visible = true")
    List<App> findByRatingGreaterThanEqualAndVisibleTrue(@Param("minRating") Double minRating);
    
    @Query("SELECT a FROM App a WHERE a.ownerId = :ownerId AND a.visible = true")
    List<App> findByOwnerIdAndVisibleTrue(@Param("ownerId") Long ownerId);
}