package com.meli.marketplace_api.model;
import java.math.BigDecimal;

public class Product {
    
    private Long id;
    private String name;
    private BigDecimal price;
    private int stock;

    public Product(Long id, String name, BigDecimal price, int stock) {

        if (id == null) throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) throw new IllegalArgumentException("El precio del producto no puede ser nulo, cero o negativo");
        if (stock < 0) throw new IllegalArgumentException("El stock del producto no puede ser negativo");

        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;

    }

    public Long getId(){
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setName(String name) {

        if (name == null || name.isBlank()) throw new IllegalArgumentException("El nombre del producto no puede ser nulo o vacio");
        this.name = name;

    }

    public boolean isAvailable() {
        return stock > 0;
    }

}
