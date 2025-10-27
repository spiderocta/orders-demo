package dev.spiderocta.dto;

public class InventoryReport {
	private String doorType;
	private String itemName;
	private String category;
	private Integer quantityAvailable;
	private String generatedAt;
	private boolean lowStockAlert;

	public InventoryReport(String doorType, String itemName, String category, Integer quantityAvailable,
			String generatedAt, boolean lowStockAlert) {
		this.doorType = doorType;
		this.itemName = itemName;
		this.category = category;
		this.quantityAvailable = quantityAvailable;
		this.generatedAt = generatedAt;
		this.lowStockAlert = lowStockAlert;
	}

	public String getDoorType() {
		return doorType;
	}

	public void setDoorType(String doorType) {
		this.doorType = doorType;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Integer getQuantityAvailable() {
		return quantityAvailable;
	}

	public void setQuantityAvailable(Integer quantityAvailable) {
		this.quantityAvailable = quantityAvailable;
	}

	public String getGeneratedAt() {
		return generatedAt;
	}

	public void setGeneratedAt(String generatedAt) {
		this.generatedAt = generatedAt;
	}

	public boolean isLowStockAlert() {
		return lowStockAlert;
	} // Use isLowStockAlert for boolean

	public void setLowStockAlert(boolean lowStockAlert) {
		this.lowStockAlert = lowStockAlert;
	}
}