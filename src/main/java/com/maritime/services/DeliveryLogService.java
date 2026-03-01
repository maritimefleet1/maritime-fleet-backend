package com.maritime.services;


import com.maritime.dto.ItemWithHistoryDTO;
import com.maritime.entity.DeliveryLog;
import com.maritime.entity.Item;
import com.maritime.repositories.DeliveryLogRepository;
import com.maritime.repositories.ItemRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class DeliveryLogService {

    @Autowired
    private DeliveryLogRepository deliveryLogRepository;

    @Autowired
    private ItemRepository itemRepository;
    
    public DeliveryLog saveDeliveryLog(DeliveryLog log) {
        Long itemId = log.getItemId();
        Item item = itemRepository.findById(itemId).orElseThrow(() -> new RuntimeException("Item not found"));
        item.setPendingQty(item.getPendingQty() - log.getDeliveredQty());
        itemRepository.save(item);
        return deliveryLogRepository.save(log);
    }
    public List<DeliveryLog> getDeliveryHistory(Long itemId) {
        return deliveryLogRepository.findByItemIdOrderByDeliveryDateDesc(itemId);
    }
    public Page<ItemWithHistoryDTO> getItemsWithHistoryForPrint(Long sheetId, Pageable pageable) {
    // 1. Fetch the paginated items (just like your normal view)
    Page<Item> itemsPage = itemRepository.findBySheetId(sheetId, pageable);
    
    // 2. Extract the IDs for the current page
    List<Long> itemIds = itemsPage.getContent().stream()
            .map(Item::getId)
            .collect(Collectors.toList());

    // 3. Fetch ALL logs for these specific items in ONE query
    List<DeliveryLog> allLogs = deliveryLogRepository.findByItemIdInOrderByDeliveryDateDesc(itemIds);
    
    // 4. Group the logs by Item ID in memory for lightning-fast matching
    Map<Long, List<DeliveryLog>> logsByItem = allLogs.stream()
            .collect(Collectors.groupingBy(DeliveryLog::getItemId));

    // 5. Map the Items to the DTO
    return itemsPage.map(item -> {
        List<DeliveryLog> history = logsByItem.getOrDefault(item.getId(), List.of());
        Double totalDelivered = history.stream().mapToDouble(DeliveryLog::getDeliveredQty).sum();
        
        return new ItemWithHistoryDTO(item, history, totalDelivered);
    });
}
}