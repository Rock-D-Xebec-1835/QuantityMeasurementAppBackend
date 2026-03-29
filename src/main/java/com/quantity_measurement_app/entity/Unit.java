package com.quantity_measurement_app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "units")
@Data
public class Unit {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Enumerated(EnumType.STRING)
	private QuantityType type;
	private String label;
	private String symbol;
	
	public Unit() {}
	
	public Unit(QuantityType type, String label, String symbol) {
		this.type = type;
		this.label = label;
		this.symbol = symbol;
	}
	
	public Long getId() {
	    return id;
	}

	public QuantityType getType() {
	    return type;
	}

	public String getLabel() {
	    return label;
	}

	public String getSymbol() {
	    return symbol;
	}
	
	public void setId(Long id) {
	    this.id = id;
	}

	public void setType(QuantityType type) {
	    this.type = type;
	}

	public void setLabel(String label) {
	    this.label = label;
	}

	public void setSymbol(String symbol) {
	    this.symbol = symbol;
	}
}
