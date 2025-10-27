package dev.spiderocta.dto;

import java.time.LocalDateTime;
import java.util.List;

import dev.spiderocta.entity.DoorOrder;

public class DoorOrderResponse {
	private Long id;
	private String type;
	private Integer projectNumber;
	private Integer quantity;
	private Integer height;
	private Integer width;
	private Integer thickness;
	private Integer bladesCount;
	private String frameType;
	private String sheetColor;
	private Double ppgSheetThickness;
	private String brand;
	private String model;
	private List<String> accessories;
	private String rail;
	private String customColor;
	private Boolean hasCloser;
	private LocalDateTime createdAt;

	public DoorOrderResponse(DoorOrder order) {
		this.id = order.getId();
		this.type = order.getType();
		this.projectNumber = order.getProjectNumber();
		this.quantity = order.getQuantity();
		this.height = order.getHeight();
		this.width = order.getWidth();
		this.thickness = order.getThickness();
		this.bladesCount = order.getBladesCount();
		this.frameType = order.getFrameType();
		this.sheetColor = order.getSheetColor();
		this.ppgSheetThickness = order.getPpgSheetThickness();
		this.brand = order.getBrand();
		this.model = order.getModel();
		this.accessories = order.getAccessories();
		this.rail = order.getRail();
		this.customColor = order.getCustomColor();
		this.hasCloser = order.getHasCloser();
		this.createdAt = order.getCreatedAt();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getProjectNumber() {
		return projectNumber;
	}

	public void setProjectNumber(Integer projectNumber) {
		this.projectNumber = projectNumber;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}

	public Integer getThickness() {
		return thickness;
	}

	public void setThickness(Integer thickness) {
		this.thickness = thickness;
	}

	public Integer getBladesCount() {
		return bladesCount;
	}

	public void setBladesCount(Integer bladesCount) {
		this.bladesCount = bladesCount;
	}

	public String getFrameType() {
		return frameType;
	}

	public void setFrameType(String frameType) {
		this.frameType = frameType;
	}

	public String getSheetColor() {
		return sheetColor;
	}

	public void setSheetColor(String sheetColor) {
		this.sheetColor = sheetColor;
	}

	public Double getPpgSheetThickness() {
		return ppgSheetThickness;
	}

	public void setPpgSheetThickness(Double ppgSheetThickness) {
		this.ppgSheetThickness = ppgSheetThickness;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public List<String> getAccessories() {
		return accessories;
	}

	public void setAccessories(List<String> accessories) {
		this.accessories = accessories;
	}

	public String getRail() {
		return rail;
	}

	public void setRail(String rail) {
		this.rail = rail;
	}

	public String getCustomColor() {
		return customColor;
	}

	public void setCustomColor(String customColor) {
		this.customColor = customColor;
	}

	public Boolean getHasCloser() {
		return hasCloser;
	}

	public void setHasCloser(Boolean hasCloser) {
		this.hasCloser = hasCloser;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
}