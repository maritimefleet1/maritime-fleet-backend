package com.maritime.repositories;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.maritime.entity.Sheet;

@Repository
public interface SheetRepository extends JpaRepository<Sheet, Long> {
    List<Sheet> findByVesselIdOrderByCreatedOnDesc(Long vesselId);
}