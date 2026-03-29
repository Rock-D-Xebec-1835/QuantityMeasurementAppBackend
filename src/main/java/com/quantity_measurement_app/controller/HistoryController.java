package com.quantity_measurement_app.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quantity_measurement_app.entity.History;
import com.quantity_measurement_app.repository.HistoryRepository;

@RestController
@RequestMapping("/history")
public class HistoryController {
	@Autowired
	private HistoryRepository historyRepository;
	
	@GetMapping
	public List<History> getAllHistory(){
		return historyRepository.findAll();
	}
	
	@PostMapping
	public History addHistory(@RequestBody History history) {
		history.setTimestamp(LocalDateTime.now());
		return historyRepository.save(history);
	}
	
	@DeleteMapping
	public void clearHistory() {
		historyRepository.deleteAll();
	}
}
