package dev.spiderocta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;

public class DoorOrderRequest {
	@NotBlank
	private String type;

	@NotNull
	private Integer projectNumber;

	@NotNull
	@Positive
	private Integer quantity;

	@NotNull
	@Positive
	private Integer height;

	@NotNull
	@Positive
	private Integer width;

	@NotNull
	private Integer thickness;

	@NotNull
	private Integer bladesCount;

	@NotBlank
	private String frameType;

	private String sheetColor;

	@NotNull
	private Double ppgSheetThickness;

	@NotBlank
	private String brand;

	@NotBlank
	private String model;

	private List<String> accessories;

	private String rail;

	private String customColor;

	private Boolean hasCloser;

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
}