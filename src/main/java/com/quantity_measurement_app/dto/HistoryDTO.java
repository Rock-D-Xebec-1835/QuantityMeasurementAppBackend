package com.quantity_measurement_app.dto;

public class HistoryDTO {
	
	private String expression;
	private String result;
	
	public HistoryDTO() {}
	
	public HistoryDTO(String expression, String result) {
		this.expression = expression;
		this.result = result;
	}
	
	public String getExpression() {
		return expression;
	}
	
	public String getResult() {
		return result;
	}
}
