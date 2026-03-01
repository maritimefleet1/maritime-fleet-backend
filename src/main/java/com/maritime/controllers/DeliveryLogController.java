package com.maritime.controllers;

import com.maritime.dto.ApiResponse;
import com.maritime.dto.ItemWithHistoryDTO;
import com.maritime.entity.DeliveryLog;
import com.maritime.services.DeliveryLogService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryLogController {

    @Autowired
    private DeliveryLogService deliveryLogService;

    @PostMapping
    public ResponseEntity<ApiResponse<DeliveryLog>> addDelivery(@RequestBody DeliveryLog log) {
        try {
            DeliveryLog savedLog = deliveryLogService.saveDeliveryLog(log);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Delivery recorded successfully", savedLog));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to record delivery: " + e.getMessage()));
        }
    }
    @GetMapping("/item/{itemId}")
    public ResponseEntity<ApiResponse<List<DeliveryLog>>> getDeliveryHistory(@PathVariable Long itemId) {
        try {
            // Fetch logs sorted by newest first
            List<DeliveryLog> history = deliveryLogService.getDeliveryHistory(itemId);
                
            return ResponseEntity.ok(ApiResponse.success("Delivery history fetched", history));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to fetch delivery history"));
        }
    }
    @GetMapping("/sheet/{sheetId}/print")
public ResponseEntity<ApiResponse<Page<ItemWithHistoryDTO>>> getPrintData(
        @PathVariable Long sheetId,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size) {
    
    PageRequest pageable = PageRequest.of(page, size);
    Page<ItemWithHistoryDTO> printData = deliveryLogService.getItemsWithHistoryForPrint(sheetId, pageable);
    
    return ResponseEntity.ok(ApiResponse.success("Print data fetched", printData));
}
}