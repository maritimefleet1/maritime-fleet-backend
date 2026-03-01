package com.maritime.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data 
@Entity
@Table(name = "items")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sheet_id", nullable = false)
    private Long sheetId;

    @Column(name = "item_name", nullable = false)
    private String name;

    @Column(name = "total_qty", nullable = false)
    private Integer totalQty;

    @Column(name = "unit", length = 50)
    private String unit;

    @Column(name = "expected_date")
    private LocalDate deliveryDate;

    @Column(name = "price_per_unit")
    private Double price;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

        @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_on", updatable = false)
    private LocalDateTime createdOn = LocalDateTime.now();

    @Column(name = "pending_qty")
    private Integer pendingQty;
}

