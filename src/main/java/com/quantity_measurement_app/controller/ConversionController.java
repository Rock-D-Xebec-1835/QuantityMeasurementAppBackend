package com.quantity_measurement_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quantity_measurement_app.entity.Conversion;
import com.quantity_measurement_app.exception.ResourceNotFoundException;
import com.quantity_measurement_app.repository.ConversionRepository;


@RestController
@RequestMapping("/conversions")
public class ConversionController {
	@Autowired
	private ConversionRepository conversionRepository;
	
	@GetMapping("/all")
	public List<Conversion> getAllConversions(){
		return conversionRepository.findAll();
	}
	
	@GetMapping
	public Conversion getConversion(@RequestParam String from, @RequestParam String to) {
		return conversionRepository.findByFromUnit_SymbolAndToUnit_Symbol(from, to).orElseThrow(() -> new ResourceNotFoundException("Conversion not found: " + from + "-> " + to));
	}
	
	@GetMapping("/from")
	public List<Conversion> getConversionFrom(@RequestParam String from) {
		return conversionRepository.findByFromUnitSymbol(from);
	}
	
	@GetMapping("/to")
	public List<Conversion> getConversionTo(@RequestParam String to) {
		return conversionRepository.findByToUnitSymbol(to);
	}
	
	@PostMapping
	public Conversion addConversion(@RequestBody Conversion conversion) {
		System.out.println("FROM UNIT ID: " + (conversion.getFromUnit() != null ? conversion.getFromUnit().getId() : null));
		System.out.println("TO UNIT ID: " + (conversion.getToUnit() != null ? conversion.getToUnit().getId() : null));
		System.out.println("FACTOR: " + conversion.getFactor());
		System.out.println("FORMULA: " + conversion.getFormula());
		return conversionRepository.save(conversion);
	}
}

