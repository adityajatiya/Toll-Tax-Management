package com.example.tollmanagement.repository;

import com.example.tollmanagement.model.TollBooth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TollBoothRepository extends JpaRepository<TollBooth, Long> {
    Optional<TollBooth> findByBoothCode(String boothCode);
    boolean existsByBoothCode(String boothCode);
}

