package com.quantity_measurement_app.entity;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "history")
@Data
public class History {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long id;
	@Enumerated(EnumType.STRING)
	private QuantityType type;
	private String action;
	private String expression;
	private String result;
	private LocalDateTime timestamp;
	
	public History() {}
		
	public History(QuantityType type, String action, String expression, String result) {
		this.type = type;
		this.action = action;
		this.expression = expression;
		this.result = result;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public QuantityType getType() {
		return type;
	}

	public void setType(QuantityType type) {
		this.type = type;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getExpression() {
		return expression;
	}

	public void setExpression(String expression) {
		this.expression = expression;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	@PrePersist
	public void onCreate() {
		this.timestamp = LocalDateTime.now();
	}
	
}
