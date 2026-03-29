package com.quantity_measurement_app.service;

import java.util.function.LongToDoubleFunction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.convert.DtoInstantiatingConverter;
import org.springframework.stereotype.Service;

import com.quantity_measurement_app.dto.MeasurementDTO;
import com.quantity_measurement_app.entity.Conversion;
import com.quantity_measurement_app.exception.ResourceNotFoundException;
import com.quantity_measurement_app.repository.ConversionRepository;

@Service
public class ConversionService {
	
	@Autowired
	private ConversionRepository conversionRepository;
	
	public double convert(MeasurementDTO dto) {
		String from = dto.getFromUnit();
		String to = dto.getToUnit();
		double value = dto.getFromValue();
		
		if(from.equals(to)) {
			return value;
		}
		
		Conversion conv = conversionRepository.findByFromUnit_SymbolAndToUnit_Symbol(from, to).orElseThrow(() -> new ResourceNotFoundException("Conversion not found"));
		return applyConversion(value, conv);
	}
	
	public double applyConversion(double value, Conversion conv) {
		if(conv.getFactor() != null) {
			return Math.round(value * conv.getFactor() * 1_000_000d) / 1_000_000d;
		}
		
		String expr = conv.getFormula().replace("x", String.valueOf(value));
		
		try {
			return evalExpression(expr);
		}
		catch(Exception e) {
			throw new RuntimeException("Invalid Formula");
		}
	}
	
	public double evalExpression(String expr) {
		if(expr.contains("+")) {
			String[] parts = expr.split("\\+");
			return Double.parseDouble(parts[0]) + Double.parseDouble(parts[1]);
		}
		
		if(expr.contains("-")) {
			String[] parts = expr.split("\\-");
			return Double.parseDouble(parts[0]) - Double.parseDouble(parts[1]);
		}
		
		if(expr.contains("*")) {
			String[] parts = expr.split("\\*");
			return Double.parseDouble(parts[0]) * Double.parseDouble(parts[1]);
		}
		
		if(expr.contains("/")) {
			String[] parts = expr.split("/");
			return Double.parseDouble(parts[0]) / Double.parseDouble(parts[1]);
		}
		
		return Double.parseDouble(expr);
	}
}
