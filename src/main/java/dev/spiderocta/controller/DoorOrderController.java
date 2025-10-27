package dev.spiderocta.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.spiderocta.dto.DoorOrderRequest;
import dev.spiderocta.dto.DoorOrderResponse;
import dev.spiderocta.dto.InventoryReport;
import dev.spiderocta.dto.RestockRequest;
import dev.spiderocta.entity.DoorOrder;
import dev.spiderocta.service.DoorOrderService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class DoorOrderController {
	@Autowired
	private DoorOrderService service;

	@PostMapping
	public ResponseEntity<?> createOrder(@Valid @RequestBody DoorOrderRequest request) {
		try {
			DoorOrder order = service.createOrder(request);
			return ResponseEntity.ok(new DoorOrderResponse(order));
		} catch (IllegalStateException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@PostMapping("/restock")
	public ResponseEntity<?> restockInventory(@Valid @RequestBody RestockRequest request) {
		try {
			service.restockInventory(request);
			return ResponseEntity.ok().build();
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}

	@GetMapping("/inventory-report")
    public ResponseEntity<List<InventoryReport>> getInventoryReport(
            @RequestParam(required = false) String doorType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        List<InventoryReport> report = service.getInventoryReport(doorType, pageable);
        return ResponseEntity.ok(report);
    }

	@GetMapping
	public ResponseEntity<List<DoorOrderResponse>> getAllOrders() {
		List<DoorOrder> orders = service.getAllOrders();
		List<DoorOrderResponse> responses = orders.stream().map(DoorOrderResponse::new).collect(Collectors.toList());
		return ResponseEntity.ok(responses);
	}

	@GetMapping("/{id}")
	public ResponseEntity<DoorOrderResponse> getOrderById(@PathVariable Long id) {
		DoorOrder order = service.getOrderById(id);
		if (order == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(new DoorOrderResponse(order));
	}
}