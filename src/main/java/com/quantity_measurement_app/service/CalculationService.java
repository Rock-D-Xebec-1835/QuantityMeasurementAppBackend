package com.quantity_measurement_app.service;

import org.springframework.stereotype.Service;

import com.quantity_measurement_app.dto.MeasurementDTO;

@Service
public class CalculationService {
	
	public String compare(MeasurementDTO dto, double base1, double base2) {
		
		double v1 = dto.getFromValue();
		double v2 = dto.getToValue();
		String u1 = dto.getFromUnit();
		String u2 = dto.getToUnit();
		
		if(Double.isNaN(v1) || Double.isNaN(v2)) {
			return "Invalid Values - Cannot compare";
		}
		
		if(base1 > base2) {
			return v1 + " " + u1 + " is GREATER THAN " + v2 + " " + u2;
		}
		
		if(base1 < base2) {
			return v1 + " " + u1 + " is LESS THAN " + v2 + " " + u2;
		}
		
		return v1 + " " + u1 + " is EQUAL TO " + v2 + " " + u2;
	}
	
	public double performArithmetic(MeasurementDTO dto, double v2norm) {
		double v1 = dto.getFromValue();
		String op = dto.getOperator();
		if(Double.isNaN(v1) || Double.isNaN(v2norm)) {
			throw new RuntimeException("Invalid Number");
		}
		
		return switch(op) {
			case "+" -> round(v1+v2norm);
			case "-" -> round(v1-v2norm);
			case "*" -> round(v1*v2norm);
			case "/" -> {
				if(v2norm == 0) throw new RuntimeException("Unknown Operator");
				yield round(v1 / v2norm);
			}
			default -> throw new RuntimeException("Invalid Operator");
		};
	}
	
	private double round(double val) {
		return Math.round(val * 1_000_000d) / 1_000_000d;
	}
}
