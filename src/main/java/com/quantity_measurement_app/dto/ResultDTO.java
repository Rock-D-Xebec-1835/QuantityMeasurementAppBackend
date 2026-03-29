package com.quantity_measurement_app.dto;

public class ResultDTO {
	
	private String result;
	private String unit;
	
	public ResultDTO() {}
	
	public ResultDTO(String result, String unit) {
		this.result = result;
		this.unit = unit;
	}
	
	public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
