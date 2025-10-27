package dev.spiderocta.dto;

public class RestockRequest {
	private String doorType;
	private String itemName;
	private Integer quantityToAdd;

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

	public Integer getQuantityToAdd() {
		return quantityToAdd;
	}

	public void setQuantityToAdd(Integer quantityToAdd) {
		this.quantityToAdd = quantityToAdd;
	}
}