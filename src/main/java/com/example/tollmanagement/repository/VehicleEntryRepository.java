package com.example.tollmanagement.repository;

import com.example.tollmanagement.model.VehicleEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for VehicleEntry entity
 * 
 * Spring Data JPA automatically implements this interface at runtime.
 * Provides CRUD operations and custom query methods.
 */
@Repository
public interface VehicleEntryRepository extends JpaRepository<VehicleEntry, Long> {
    
    /**
     * Find all entries for a specific vehicle number
     * Spring Data JPA automatically generates implementation based on method name
     */
    List<VehicleEntry> findByVehicleNumber(String vehicleNumber);
    
    /**
     * Find all entries between two timestamps (used for daily summaries)
     * 
     * @param start Start of time range (inclusive)
     * @param end End of time range (inclusive)
     * @return List of vehicle entries in the time range
     */
    @Query("SELECT v FROM VehicleEntry v WHERE v.timestamp >= :start AND v.timestamp <= :end ORDER BY v.timestamp DESC")
    List<VehicleEntry> findByTimestampBetween(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}
