package com.example.ecommerce.entities;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

import com.example.ecommerce.annotation.Check;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payments")
public class Payment implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Instant moment;

	@JsonIgnore
	@OneToOne
	@MapsId
	private Order order;
	
	public Payment() {
	}

	public Payment(Long id, Instant moment, Order order) {
		super();
		this.id = id;
		this.moment = moment;
		this.order = order;
	}

//	@Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 1 }")
	public Long getId() {
		return id;
	}

//	@Check(validation = "check-effect id 1", args = { "1" })
	public void setId(Long id) {
		this.id = id;
	}

//	@Check(validation = "check-expect %s \"2025-06-11T14:30:00Z\"", mockValues = "{ \"moment\": \"2025-06-11T14:30:00Z\" }")
	public Instant getMoment() {
		return moment;
	}

//	@Check(validation = "check-effect moment \"2025-06-11T14:30:00Z\"", args = { "2025-06-11T14:30:00Z" })
	public void setMoment(Instant moment) {
		this.moment = moment;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Payment other = (Payment) obj;
		return Objects.equals(id, other.id);
	}

}
