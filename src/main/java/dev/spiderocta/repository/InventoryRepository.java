package dev.spiderocta.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.spiderocta.entity.Inventory;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
	List<Inventory> findByDoorTypeAndItemName(String doorType, String itemName);

	List<Inventory> findByDoorType(String doorType);
}