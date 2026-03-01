package com.maritime.repositories;

import com.maritime.entity.DeliveryLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DeliveryLogRepository extends JpaRepository<DeliveryLog, Long> {
    // We will use this later when building the "History" view for an item
    List<DeliveryLog> findByItemIdOrderByDeliveryDateDesc(Long itemId);
    List<DeliveryLog> findByItemIdInOrderByDeliveryDateDesc(List<Long> itemIds);
}