package com.quantity_measurement_app.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.quantity_measurement_app.entity.QuantityType;
import com.quantity_measurement_app.entity.Unit;
import com.quantity_measurement_app.repository.UnitRepostory;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/units")
public class UnitController {
	@Autowired
	private UnitRepostory unitRepostory;
	
	@GetMapping
	public List<Unit> getUnitsByType(@RequestParam String type){
		QuantityType qt = QuantityType.valueOf(type.toUpperCase());
		return unitRepostory.findByType(qt);
	}
	
	@PostMapping
	public Unit addUnit(@RequestBody Unit unit) {
	    System.out.println("TYPE: " + unit.getType());
	    System.out.println("LABEL: " + unit.getLabel());
	    System.out.println("SYMBOL: " + unit.getSymbol());

	    return unitRepostory.save(unit);
	}
}
