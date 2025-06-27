package com.example.ecommerce.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.example.ecommerce.annotation.Check;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String email;
	private String phone;
	private String password;
	
	@JsonIgnore
	@OneToMany(mappedBy = "client")
	private List<Order> orders = new ArrayList<>();

	public User() {
	}

	public User(Long id, String name, String email, String phone, String password) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.password = password;
	}

//	@Check(validation = "check-expect %s 1", mockValues = "{ \"id\": 1 }")
	public Long getId() {
		return id;
	}

//	@Check(validation = "check-effect id 1", args = { "1" })
	public void setId(Long id) {
		this.id = id;
	}

//	@Check(validation = "check-expect %s user_name", mockValues = "{ \"name\": \"user_name\" }")
	public String getName() {
		return name;
	}

//	@Check(validation = "check-effect name user_name", args = { "user_name" })
	public void setName(String name) {
		this.name = name;
	}

//	@Check(validation = "check-expect %s \"user@example.com\"", mockValues = "{ \"email\": \"user@example.com\" }")
	public String getEmail() {
		return email;
	}

//	@Check(validation = "check-effect email \"user@example.com\"", args = { "user@example.com" })
	public void setEmail(String email) {
		this.email = email;
	}

//	@Check(validation = "check-expect %s \"819999-9999\"", mockValues = "{ \"phone\": \"819999-9999\" }")
	public String getPhone() {
		return phone;
	}

//	@Check(validation = "check-effect phone \"819999-9999\"", args = { "819999-9999" })
	public void setPhone(String phone) {
		this.phone = phone;
	}

//	@Check(validation = "check-expect %s user_password", mockValues = "{ \"password\": \"user_password\" }")
	public String getPassword() {
		return password;
	}

//	@Check(validation = "check-effect password user_password", args = { "user_password" })
	public void setPassword(String password) {
		this.password = password;
	}

	public List<Order> getOrders() {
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
		User other = (User) obj;
		return id == other.id;
	}

}
