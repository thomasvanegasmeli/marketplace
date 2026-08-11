package com.meli.marketplace_api.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers")
@PrimaryKeyJoinColumn(name = "id")
public class Customer extends User implements IBuyer {

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "customer_shipping_addresses", joinColumns = @JoinColumn(name = "customer_id"))
    @Column(name = "shipping_address", nullable = false)
    private final List<String> shippingAddresses = new ArrayList<>();

    protected Customer() {
    }

    public Customer(String name, String email, String phoneNumber, List<String> shippingAddresses) {
        super(name, email, phoneNumber);
        setShippingAddresses(shippingAddresses);
    }

    public List<String> getShippingAddresses() {
        return Collections.unmodifiableList(shippingAddresses);
    }

    public void setShippingAddresses(List<String> shippingAddresses) {
        this.shippingAddresses.clear();
        if (shippingAddresses == null || shippingAddresses.isEmpty()) {
            throw new IllegalArgumentException("La lista de direcciones de envio no puede ser nula o vacia");
        }
        shippingAddresses.forEach(this::addShippingAddress);
    }

    public void addShippingAddress(String address) {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("La direccion de envio no puede ser nula o vacia");
        }
        this.shippingAddresses.add(address);
    }

    @Override
    public void purchaseProduct(Long productId, Integer quantity) {
        if (productId == null) {
            throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        }
        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException("La cantidad no puede ser nula, cero o negativa");
        }
    }
}
