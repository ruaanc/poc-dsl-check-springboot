package com.example.ecommerce.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.example.ecommerce.annotation.Check;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String description;
	private Double price;
	private String imgUrl;

	@ManyToMany
	@JoinTable(name = "product_category", joinColumns = @JoinColumn(name = "product_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
	private Set<Category> categories = new HashSet<>();
	
	@OneToMany(mappedBy = "id.product")
	private Set<OrderItem> items = new HashSet<>();
	
	public Product() {
	}

	public Product(Long id, String name, String description, Double price, String imgUrl) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.price = price;
		this.imgUrl = imgUrl;
	}

//	@Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 1 }")
	public Long getId() {
		return id;
	}

//	@Check(validation = "check-effect id 1", args = { "1" })
	public void setId(Long id) {
		this.id = id;
	}

//	@Check(validation = "check-expect %s product_name", mockValues = "{ \"name\": \"product_name\" }")
	public String getName() {
		return name;
	}

//	@Check(validation = "check-effect name Product", args = { "Product" })
	public void setName(String name) {
		this.name = name;
	}

//	@Check(validation = "check-expect %s product_description", mockValues = "{ \"description\": \"product_description\" }")
	public String getDescription() {
		return description;
	}

//	@Check(validation = "check-effect description product_description", args = { "product_description" })
	public void setDescription(String description) {
		this.description = description;
	}

//	@Check(validation = "check-expect %s 2.50", mockValues = "{ \"price\": 2.50 }")
	public Double getPrice() {
		return price;
	}

//	@Check(validation = "check-effect price 100.25", args = { "100.25" })
	public void setPrice(Double price) {
		this.price = price;
	}

//	@Check(validation = "check-expect %s \"https://example.jpg\"", mockValues = "{ \"imgUrl\": \"https://example.jpg\" }")
	public String getImgUrl() {
		return imgUrl;
	}

//	@Check(validation = "check-effect imgUrl \"https://example.jpg\"", args = { "https://example.jpg" })
	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

	public Set<Category> getCategories() {
		return categories;
	}
	
	@JsonIgnore
	public Set<Order> getOrders(){
		Set<Order> orders = new HashSet<>();
		for(OrderItem orderItem : items) {
			orders.add(orderItem.getOrder());
		}
		return orders;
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
		Product other = (Product) obj;
		return Objects.equals(id, other.id);
	}

}
