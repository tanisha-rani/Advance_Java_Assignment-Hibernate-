package com.lpu.hibernate.Product;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="product")
public class Product {
	@Id
	private int  id;
	private String name;
	private String description;
	private String category;
	private int quantity;
	private double price;
	private String sku;
	private boolean active;
	
	public Product() {
		
	}
	
	public Product(int id, String name, String description, String category, int quantity, double price, String sku,
			boolean active) {
		
		this.id = id;
		this.name = name;
		this.description = description;
		this.category = category;
		this.quantity = quantity;
		this.price = price;
		this.sku = sku;
		this.active = active;
	}
	public long getId() {
		return id;
	}
	public void setId(int  id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getSku() {
		return sku;
	}
	public void setSku(String sku) {
		this.sku = sku;
	}
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
	
	@Override
	public String toString() {
	    return "Product{" +
	            "id=" + id +
	            ", name='" + name + '\'' +
	            ", description='" + description + '\'' +
	            ", category='" + category + '\'' +
	            ", quantity=" + quantity +
	            ", price=" + price +
	            ", sku='" + sku + '\'' +
	            ", active=" + active +
	            '}';
	}

}
