package com.quantity_measurement_app.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quantity_measurement_app.dto.MeasurementDTO;
import com.quantity_measurement_app.dto.ResultDTO;
import com.quantity_measurement_app.entity.History;
import com.quantity_measurement_app.repository.HistoryRepository;
import com.quantity_measurement_app.service.CalculationService;
import com.quantity_measurement_app.service.ConversionService;

@RestController
@RequestMapping("/calculate")
public class CalculationController {
	@Autowired
	private ConversionService conversionService;
	@Autowired
	private CalculationService calculationService;
	@Autowired
	private HistoryRepository historyRepository;
	@PostMapping
	public ResultDTO calculate(@RequestBody MeasurementDTO dto) {
		String action = dto.getAction();
		
		String expression = "";
		String resultStr = "";
		String unit = "";
		
		// CONVERSION
		if("Conversion".equalsIgnoreCase(action)) {
			double result = conversionService.convert(dto);
			expression = dto.getFromValue() + " " + dto.getFromUnit() + " → " + dto.getToUnit();
			resultStr = String.valueOf(result);
			unit = dto.getToUnit();
		}
		
		// COMPARISON
		else if("Comparison".equalsIgnoreCase(action)) {
			double v1 = dto.getFromValue();
			double v2 = dto.getToValue();
			
			if(!dto.getFromUnit().equals(dto.getToUnit())) {
				v1 = conversionService.convert(dto);
			}
			String result = calculationService.compare(dto, v1, v2);
			expression = dto.getFromValue() + " " + dto.getFromUnit() + " vs " + dto.getToValue() + " " + dto.getToUnit();

			resultStr = result;
			unit = "";
		}
		
		// ARITHMETIC
		else if("Arithmetic".equalsIgnoreCase(action)) {
			double v2Norm = dto.getToValue();
			if(!dto.getFromUnit().equals(dto.getToUnit())) {
				MeasurementDTO temp = new MeasurementDTO();
				temp.setFromValue(dto.getToValue());
				temp.setFromUnit(dto.getToUnit());
				temp.setToUnit(dto.getFromUnit());
				v2Norm = conversionService.convert(temp);
			}
			
			double result = calculationService.performArithmetic(dto, v2Norm);
			expression = dto.getFromValue() + " " + dto.getFromUnit() + " " + dto.getOperator() + " " + dto.getToValue() + " " + dto.getToUnit();
			resultStr = String.valueOf(result);
			unit = dto.getToUnit();
}
		
		else {
			throw new RuntimeException("Invalid Action: " + action);
		}
		
		// SAVE HISTORY
		History history = new History();
		history.setType(dto.getType());
		history.setAction(action);
		history.setExpression(expression);
		history.setResult(resultStr);
		history.setTimestamp(LocalDateTime.now());
		
		historyRepository.save(history);
		return new ResultDTO(resultStr, unit);
	}
}
