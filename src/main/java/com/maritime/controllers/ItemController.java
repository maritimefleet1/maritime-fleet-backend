package com.maritime.controllers;
import com.maritime.dto.ApiResponse; // Make sure to import your new DTO
import com.maritime.entity.Item;
import com.maritime.repositories.ItemRepository;
import com.maritime.services.ItemService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    @Autowired
    private ItemService itemService;
@Autowired
    private ItemRepository itemRepository;
    @PostMapping
    public ResponseEntity<ApiResponse<Item>> addItem(@RequestBody Item item) {
        try {
            item.setPendingQty(item.getTotalQty());
            Item savedItem = itemService.createItem(item);
            
            // Return 201 Created with the success payload
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Item added successfully to the sheet", savedItem));
                    
        } catch (Exception e) {
            e.printStackTrace(); 
            
            // Return 500 Internal Server Error with the error payload
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to save item: " + e.getMessage()));
        }
    }
    @GetMapping("/sheet/{sheetId}")
    public ResponseEntity<ApiResponse<Page<Item>>> getItemsBySheet(
            @PathVariable Long sheetId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
            
        try {
            Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                    : Sort.by(sortBy).descending();
            
            Pageable pageable = PageRequest.of(page, size, sort);
            Page<Item> itemsPage = itemRepository.findBySheetIdOrderByCreatedOn(sheetId, pageable);
            
            return ResponseEntity.ok(ApiResponse.success("Items fetched successfully", itemsPage));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(ApiResponse.error("Failed to fetch items: " + e.getMessage()));
        }
    }
}