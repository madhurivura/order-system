package com.madhuri.inventory_service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InventoryService {
    @Autowired
    InventoryRepo inventoryRepo;

    public InventoryResponse checkStock(String productId) {
        Inventory inventory = inventoryRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("product not found in inventory"));

        return new InventoryResponse(productId, inventory.getQuantity()>0);
    }

    public Inventory addInventory(String productId, int quantity) {
        return inventoryRepo.save(Inventory.builder()
                .productId(productId)
                .quantity(quantity)
                .build());
    }

    public Inventory addQuantity(String productId, int quantity) {
        Inventory inventory = inventoryRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("product not found in inventory"));

        inventory.setQuantity(inventory.getQuantity()+quantity);

        inventoryRepo.save(inventory);

        return inventory;
    }

    public Inventory reduceStock(String productId, int quantity) {
        Inventory inventory = inventoryRepo.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
        inventory.setQuantity(inventory.getQuantity() - quantity);
        inventoryRepo.save(inventory);

        return inventory;
    }

    public List<Inventory> getAllInventory() {
        List<Inventory> inventory = inventoryRepo.findAll();
        return inventory;
    }
}
