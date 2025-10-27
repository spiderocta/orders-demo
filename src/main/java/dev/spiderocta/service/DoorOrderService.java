package dev.spiderocta.service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.spiderocta.dto.DoorOrderRequest;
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

        Map<String, Inventory> inventoryMap = inventoryRepository.findAll().stream()
            .collect(Collectors.toMap(
                inv -> inv.getDoorType() + "_" + inv.getItemName(),
                inv -> inv
            ));
        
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

    private void deductInventory(Map<String, Inventory> inventoryMap, String doorType, int quantityNeeded, String itemName, String itemType) {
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