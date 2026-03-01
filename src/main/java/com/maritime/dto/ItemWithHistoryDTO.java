package com.maritime.dto;


import com.maritime.entity.Item;
import com.maritime.entity.DeliveryLog;
import lombok.Data;
import java.util.List;

@Data
public class ItemWithHistoryDTO {
    private Long id;
    private String itemName;
    private Integer requestedQty;
    private String unit;
    private Double deliveredQty;
    private Double pendingQty;
    private String price;
    private String remarks;
    private List<DeliveryLog> history;

    // Constructor to easily map from your Item entity
    public ItemWithHistoryDTO(Item item, List<DeliveryLog> history, Double deliveredQty) {
        this.id = item.getId();
        this.itemName = item.getName(); // Adjust to your Item entity's getter
        this.requestedQty = item.getTotalQty();
        this.unit = item.getUnit();
        this.price = item.getPrice() != null ? item.getPrice().toString() : "-";
        this.remarks = item.getRemarks();
        this.history = history;
        this.deliveredQty = deliveredQty;
        this.pendingQty = Math.max(0, this.requestedQty - deliveredQty);
    }
}