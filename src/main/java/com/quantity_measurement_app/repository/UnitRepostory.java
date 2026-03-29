package com.quantity_measurement_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quantity_measurement_app.entity.QuantityType;
import com.quantity_measurement_app.entity.Unit;

public interface UnitRepostory extends JpaRepository<Unit, Long>{
	List<Unit> findByType(QuantityType type);
}
