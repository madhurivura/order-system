package com.madhuri.inventory_service;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepo extends JpaRepository<Inventory, String> {
    Optional<Inventory> findByProductId(String productId);
}
