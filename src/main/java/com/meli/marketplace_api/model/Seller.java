package com.meli.marketplace_api.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "sellers")
@PrimaryKeyJoinColumn(name = "id")
public class Seller extends User implements ISellerRole {

    @OneToMany(mappedBy = "seller", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Product> products = new ArrayList<>();

    protected Seller() {
    }

    public Seller(String businessName, String email, String phoneNumber) {
        super(businessName, email, phoneNumber);
    }

    public Seller(String businessName, String email, String phoneNumber, List<Product> products) {
        this(businessName, email, phoneNumber);
        setProducts(products);
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void setProducts(List<Product> products) {
        this.products.clear();
        if (products != null) {
            products.forEach(this::addProduct);
        }
    }

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo");
        }
        if (!products.contains(product)) {
            products.add(product);
        }
        if (product.getSeller() != this) {
            product.assignSeller(this);
        }
    }

    public void removeProduct(Product product) {
        if (product == null) {
            return;
        }
        products.remove(product);
        if (product.getSeller() == this) {
            product.assignSeller(null);
        }
    }

    @Override
    public void publishProduct(Product product) {
        addProduct(product);
    }
}
