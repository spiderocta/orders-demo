package dev.spiderocta.service;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import dev.spiderocta.dto.DoorOrderRequest;
import dev.spiderocta.dto.InventoryReport;
import dev.spiderocta.dto.RestockRequest;
import dev.spiderocta.entity.DoorOrder;
import dev.spiderocta.entity.Inventory;
import dev.spiderocta.repository.DoorOrderRepository;
import dev.spiderocta.repository.InventoryRepository;

@Service
public class DoorOrderService {
	@Autowired
	private DoorOrderRepository doorOrderRepository;

	@Autowired
	private InventoryRepository inventoryRepository;

	// low stock threshold
	private static final int LOW_STOCK_THRESHOLD = 50;

	@Transactional
	public DoorOrder createOrder(DoorOrderRequest request) {
		DoorOrder order = new DoorOrder();
		order.setType(request.getType());
		order.setProjectNumber(request.getProjectNumber());
		order.setQuantity(request.getQuantity());
		order.setHeight(request.getHeight());
		order.setWidth(request.getWidth());
		order.setThickness(request.getThickness());
		order.setBladesCount(request.getBladesCount());
		order.setFrameType(request.getFrameType());
		order.setSheetColor(request.getSheetColor());
		order.setPpgSheetThickness(request.getPpgSheetThickness());
		order.setBrand(request.getBrand());
		order.setModel(request.getModel());
		order.setAccessories(request.getAccessories());
		order.setRail(request.getRail());
		order.setCustomColor(request.getCustomColor());
		order.setHasCloser(request.getHasCloser());

		int totalQuantityNeeded = request.getQuantity() * request.getBladesCount();
		String doorType = request.getType();

		// load inventory into a map
		Map<String, Inventory> inventoryMap = inventoryRepository.findAll().stream()
				.collect(Collectors.toMap(inv -> inv.getDoorType() + "_" + inv.getItemName(), inv -> inv));

		// deduct from inventory
		deductInventory(inventoryMap, doorType, totalQuantityNeeded, request.getFrameType(), "frame type");
		deductInventory(inventoryMap, doorType, totalQuantityNeeded, "PPG Sheet", "PPG sheet");

		if (request.getAccessories() != null) {
			for (String accessory : request.getAccessories()) {
				deductInventory(inventoryMap, doorType, totalQuantityNeeded, accessory, "accessory");
			}
		}

		if ("Sliding".equalsIgnoreCase(doorType) && request.getRail() != null) {
			deductInventory(inventoryMap, doorType, totalQuantityNeeded, request.getRail(), "rail");
		}

		if ("Service".equalsIgnoreCase(doorType) && Boolean.TRUE.equals(request.getHasCloser())) {
			deductInventory(inventoryMap, doorType, totalQuantityNeeded, "Closer", "closer");
		}

		inventoryRepository.saveAll(inventoryMap.values());

		return doorOrderRepository.save(order);
	}

	@Transactional
	public void restockInventory(RestockRequest request) {
		if (request.getDoorType() == null || request.getItemName() == null || request.getQuantityToAdd() == null) {
			throw new IllegalArgumentException("Door type, item name, and quantity to add are required");
		}

		String key = request.getDoorType() + "_" + request.getItemName();
		List<Inventory> existingInventory = inventoryRepository.findByDoorTypeAndItemName(request.getDoorType(),
				request.getItemName());

		Inventory inventory;
		if (existingInventory.isEmpty()) {
			inventory = new Inventory();
			inventory.setDoorType(request.getDoorType());
			inventory.setItemName(request.getItemName());
			inventory.setCategory(determineCategory(request.getItemName()));
			inventory.setQuantityAvailable(0);
		} else {
			inventory = existingInventory.get(0);
		}

		inventory.setQuantityAvailable(inventory.getQuantityAvailable() + request.getQuantityToAdd());
		inventoryRepository.save(inventory);
	}

	public List<InventoryReport> getInventoryReport(String doorType, Pageable pageable) {
		Page<Inventory> inventoryPage = (doorType != null && !doorType.isEmpty())
				? inventoryRepository.findByDoorType(doorType, pageable)
				: inventoryRepository.findAll(pageable);

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a zzz 'on' MMMM dd, yyyy");
		String generatedAt = ZonedDateTime.now(ZoneId.of("Asia/Riyadh")).format(formatter);

		return inventoryPage.getContent().stream()
				.map(inv -> new InventoryReport(inv.getDoorType(), inv.getItemName(), inv.getCategory(),
						inv.getQuantityAvailable(), generatedAt, inv.getQuantityAvailable() < LOW_STOCK_THRESHOLD // Set
																													// low
																													// stock
																													// alert
				)).collect(Collectors.toList());
	}

	private String determineCategory(String itemName) {
		if (itemName.equalsIgnoreCase("PPG Sheet") || itemName.equalsIgnoreCase("PVC")
				|| itemName.equalsIgnoreCase("Stainless Steel")) {
			return "Material";
		}
		return "Accessory"; // default for handles, rails, closers .. as discussed with kafafy
	}

	private void deductInventory(Map<String, Inventory> inventoryMap, String doorType, int quantityNeeded,
			String itemName, String itemType) {
		String key = doorType + "_" + itemName;
		Inventory inventory = inventoryMap.get(key);
		if (inventory == null || inventory.getQuantityAvailable() < quantityNeeded) {
			throw new IllegalStateException("Insufficient or unavailable " + itemType + ": " + itemName);
		}
		inventory.setQuantityAvailable(inventory.getQuantityAvailable() - quantityNeeded);
	}

	public List<DoorOrder> getAllOrders() {
		return doorOrderRepository.findAll();
	}

	public DoorOrder getOrderById(Long id) {
		return doorOrderRepository.findById(id).orElse(null);
	}
}