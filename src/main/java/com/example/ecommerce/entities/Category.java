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
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "categories")
public class Category implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	private String name;
	
	@JsonIgnore
	@ManyToMany(mappedBy = "categories")
	private Set<Product> products = new HashSet<>();

	public Category() {

	}

	public Category(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 1 }")
	@Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 2 }")
	public Long getId() {
		return id;
	}

	@Check(validation = "check-effect id 1", args = { "1" })
	@Check(validation = "check-effect id 1", args = { "2" })
	public void setId(Long id) {
		this.id = id;
	}

	@Check(validation = "check-expect %s 'name'", mockValues = "{ \"name\": \"name\" }")
	@Check(validation = "check-expect %s 'name'", mockValues = "{ \"name\": \"usuário\" }")
	public String getName() {
		return name;
	}

	@Check(validation = "check-effect name 'category'", args = { "category" })
	@Check(validation = "check-effect name 'category'", args = { "categoria" })
	public void setName(String name) {
		this.name = name;
	}
	
	public Set<Product> getProducts() {
		return products;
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
		Category other = (Category) obj;
		return Objects.equals(id, other.id);
	}
	
}
