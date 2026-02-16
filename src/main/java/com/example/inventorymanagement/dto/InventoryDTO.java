package com.example.inventorymanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
@AllArgsConstructor
public class InventoryDTO {

    private Long inventoryId;

    private Integer stockQuantity;

    private InventoryOperationType operationType;
}
