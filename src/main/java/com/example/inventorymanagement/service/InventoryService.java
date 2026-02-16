package com.example.inventorymanagement.service;

import com.example.inventorymanagement.dto.InventoryDTO;
import com.example.inventorymanagement.dto.InventoryOperationType;
import com.example.inventorymanagement.entities.Inventory;
import com.example.inventorymanagement.repositories.InventoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class InventoryService implements IInventoryService{

    @Autowired
    private InventoryRepository inventoryRepository;

    @Transactional
    @Override
    public void updateStock(InventoryDTO inventoryDTO) {

        Optional<Inventory> inventory = inventoryRepository.findById(inventoryDTO.getInventoryId());
        Inventory inventoryData = inventory.isPresent() ? inventory.get() : Inventory.builder().inventoryId(inventoryDTO.getInventoryId()).build();

        if(InventoryOperationType.INCREMENT.equals(inventoryDTO.getOperationType())) {
            inventoryData.setStock(inventoryData.getStock() + inventoryDTO.getStockQuantity() );
        }else {
            if(inventoryData.getStock() <= 0) {
                //throw exception since stock cannot be negative.
            }
            inventoryData.setStock(inventoryData.getStock() - inventoryDTO.getStockQuantity() );
        }

        inventoryRepository.save(inventoryData);
    }
}
