package com.quantity_measurement_app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quantity_measurement_app.entity.Conversion;

public interface ConversionRepository extends JpaRepository<Conversion, Long> {
	
	Optional<Conversion> findByFromUnit_SymbolAndToUnit_Symbol(String from, String to);
	List<Conversion> findByFromUnitSymbol(String from);
	List<Conversion> findByToUnitSymbol(String to);
	
}
