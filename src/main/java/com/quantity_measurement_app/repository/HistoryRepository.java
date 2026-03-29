package com.quantity_measurement_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quantity_measurement_app.entity.History;

public interface HistoryRepository extends JpaRepository<History, Long>{
	List<History> findAll();
}
