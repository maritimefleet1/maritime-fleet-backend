package com.maritime.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.maritime.entity.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // We can add custom queries later, like fetching all items for a specific vessel:
    // List<Item> findByVesselId(Long vesselId);
    Page<Item> findBySheetIdOrderByCreatedOn(Long sheetId, Pageable pageable);

    Page<Item> findBySheetId(Long sheetId, Pageable pageable);
}