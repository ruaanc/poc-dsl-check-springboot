package com.example.ecommerce.entities;

import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.example.ecommerce.annotation.Check;
import com.example.ecommerce.entities.enums.OrderStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "GMT")
	private Instant moment;

	@ManyToOne
	@JoinColumn(name = "client_id")
	private User client;
	
	@OneToMany(mappedBy = "id.order")
	private Set<OrderItem> items = new HashSet<>();
	
	private Integer orderStatus;
	
	@OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
	private Payment payment;

	public Order() {
	}

	public Order(Long id, Instant moment, OrderStatus orderStatus, User client) {
		super();
		this.id = id;
		this.moment = moment;
		setOrderStatus(orderStatus);
		this.client = client;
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

	public OrderStatus getOrderStatus() {
		return OrderStatus.valueOf(orderStatus);
	}

	public void setOrderStatus(OrderStatus orderStatus) {
		if (orderStatus != null) {
			this.orderStatus = orderStatus.getStatusCode();
		}
	}

	@Check(validation = "check-expect %s '{\"id\":1,\"name\":\"João Silva\",\"email\":\"joao.silva@example.com\",\"phone\":\"+55 81 99999-0000\",\"password\":\"123456\"}'",
			mockValues = "{ \"client\":{\"id\":1,\"name\":\"João Silva\",\"email\":\"joao.silva@example.com\",\"phone\":\"+55 81 99999-0000\",\"password\":\"123456\"}}")
	public User getClient() {
		return client;
	}

	public void setClient(User client) {
		this.client = client;
	}

	public Payment getPayment() {
		return payment;
	}

	public void setPayment(Payment payment) {
		this.payment = payment;
	}

	public Set<OrderItem> getItems(){
		return items;
	}
	
	public Double getTotal() {
		double total = 0.0;
		for(OrderItem orderItem : items) {
			total += orderItem.getSubTotal();
		}
		return total;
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
		Order other = (Order) obj;
		return Objects.equals(id, other.id);
	}

}
