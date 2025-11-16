package com.inventoryservice.repository;

import com.inventoryservice.enity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRpository extends JpaRepository<Inventory, Long> {
  public Inventory findInventoryByItemId(Long id);
}
