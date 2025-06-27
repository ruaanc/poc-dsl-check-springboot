package com.example.ecommerce.entities;

import java.io.Serializable;
import java.util.Objects;

import com.example.ecommerce.annotation.Check;
import com.example.ecommerce.entities.pk.OrderItemPK;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items")
public class OrderItem implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
	private OrderItemPK id = new OrderItemPK();
	
	private Integer quantity;
	private Double price;
	
	public OrderItem() {
	}

	public OrderItem(Order order, Product product, Integer quantity, Double price) {
		super();
		id.setOrder(order);
		id.setProduct(product);
		this.quantity = quantity;
		this.price = price;
	}
	
	@JsonIgnore
	public Order getOrder() {
		return id.getOrder();
	}
	
	public void setOrder(Order order){
		id.setOrder(order);
	}
	
	public Product getProduct() {
		return id.getProduct();
	}

	public void setProduct(Product product){
		id.setProduct(product);
	}

//	@Check(validation = "check-expect %s 2", mockValues = "{ \"quantity\": 2 }")
	public Integer getQuantity() {
		return quantity;
	}

//	@Check(validation = "check-effect quantity 1", args = { "1" })
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

//	@Check(validation = "check-expect %s 2.50", mockValues = "{ \"price\": 2.50 }")
	public Double getPrice() {
		return price;
	}

//	@Check(validation = "check-effect price 150.20", args = { "150.20" })
	public void setPrice(Double price) {
		this.price = price;
	}

//	@Check(validation = "check-expect %s 5.00", mockValues = "{ \"price\": 2.50, \"quantity\": 2 }")
	public Double getSubTotal() {
		return price * quantity;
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
		OrderItem other = (OrderItem) obj;
		return Objects.equals(id, other.id);
	}
	
}
