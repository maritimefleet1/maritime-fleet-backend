package com.maritime.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "delivery_logs")
public class DeliveryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(name = "delivered_qty", nullable = false)
    private Integer deliveredQty;

    @Column(name = "delivery_date", nullable = false)
    private LocalDate deliveryDate;

    @Column(name = "sanctioned_by")
    private String sanctionedBy;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;
}