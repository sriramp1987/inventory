package com.example.inventorymanagement.service;

import com.example.inventorymanagement.dto.InventoryDTO;

public interface IInventoryService{

    /**
     * Method to update stock quantity
     *
     * @param {@{@link InventoryDTO}}
     */
    void updateStock(InventoryDTO inventoryDTO);
}
