package com.meli.marketplace_api.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "categories")
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String name;

	@Column(length = 200)
	private String description;

    // Una categoría puede tener muchos productos.
    // Un producto pertenece a una sola categoria.
	@OneToMany(mappedBy = "category")
	private final List<Product> products = new ArrayList<>();

	protected Category() {
	}

	public Category(String name, String description) {
		setName(name);
		setDescription(description);
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("El nombre de la categoria no puede ser nulo o vacio");
		}
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Product> getProducts() {
		return Collections.unmodifiableList(products);
	}

	public void addProduct(Product product) {
		if (product == null) {
			throw new IllegalArgumentException("El producto no puede ser nulo");
		}
		if (!products.contains(product)) {
			products.add(product);
		}
		if (product.getCategory() != this) {
			product.assignCategory(this);
		}
	}

	public void removeProduct(Product product) {
		if (product == null) {
			return;
		}
		products.remove(product);
		if (product.getCategory() == this) {
			product.assignCategory(null);
		}
	}
}
