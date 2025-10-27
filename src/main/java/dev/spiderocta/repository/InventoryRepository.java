package dev.spiderocta.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.spiderocta.entity.Inventory;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    List<Inventory> findByDoorTypeAndItemName(String doorType, String itemName);
    Page<Inventory> findByDoorType(String doorType, Pageable pageable);
    Page<Inventory> findAll(Pageable pageable);
}