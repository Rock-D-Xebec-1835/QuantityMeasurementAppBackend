package com.quantity_measurement_app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "conversions")
@Data
@NoArgsConstructor
public class Conversion {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	@ManyToOne
	@JoinColumn(name = "from_unit_id", nullable = false)
	private Unit fromUnit;
	@ManyToOne
	@JoinColumn
	private Unit toUnit;
	private Double factor;
	private String formula;
	
	public Conversion() {}
		
	public Conversion(Unit fromUnit, Unit toUnit, Double factor, String formula) {
		this.fromUnit = fromUnit;
		this.toUnit = toUnit;
		this.factor = factor;
		this.formula = formula;
	}
	
	public Long getId() {
		return id;
	}

	public Unit getFromUnit() {
		return fromUnit;
	}

	public void setFromUnit(Unit fromUnit) {
		this.fromUnit = fromUnit;
	}

	public Unit getToUnit() {
		return toUnit;
	}

	public void setToUnit(Unit toUnit) {
		this.toUnit = toUnit;
	}

	public Double getFactor() {
		return factor;
	}

	public void setFactor(Double factor) {
		this.factor = factor;
	}

	public String getFormula() {
		return formula;
	}

	public void setFormula(String formula) {
		this.formula = formula;
	}
	
}
