package com.madhuri.inventory_service;


import jakarta.ws.rs.Path;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    InventoryService inventoryService;

    @GetMapping("/check/{productId}")
    public InventoryResponse checkStock(@PathVariable String productId){
        return inventoryService.checkStock(productId);
    }

    @GetMapping
    public List<Inventory> getAllInventory(){
        return inventoryService.getAllInventory();
    }

    @PostMapping("/add/{productId}")
    public Inventory addInventory(@PathVariable String productId,@RequestParam int quantity){
        return inventoryService.addInventory(productId, quantity);
    }

    @PutMapping("/add/{productId}")
    public Inventory addQuantity(@PathVariable String productId, @RequestParam int quantity){
        return inventoryService.addQuantity(productId, quantity);
    }

    @PutMapping("/reduce/{productId}")
    public Inventory reduceInventory(
            @PathVariable String productId,
            @RequestParam int quantity) {
        return inventoryService.reduceStock(productId, quantity);
    }

}
