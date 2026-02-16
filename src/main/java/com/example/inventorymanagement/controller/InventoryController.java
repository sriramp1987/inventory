package com.example.inventorymanagement.controller;

import com.example.inventorymanagement.dto.InventoryDTO;
import com.example.inventorymanagement.service.IInventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private IInventoryService inventoryService;

    @PutMapping
    public void updateStock(@RequestBody InventoryDTO inventoryDTO) {
        inventoryService.updateStock(inventoryDTO);
    }
}
