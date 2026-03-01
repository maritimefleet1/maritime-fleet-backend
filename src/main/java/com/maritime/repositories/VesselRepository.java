package com.maritime.repositories;

import com.maritime.entity.Vessel;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VesselRepository extends JpaRepository<Vessel, Long> {
    Optional<Vessel> findByImo(String imo);
    Page<Vessel> findByNameContainingIgnoreCaseAndStatusIn(
        String name, List<String> statuses, Pageable pageable);
}