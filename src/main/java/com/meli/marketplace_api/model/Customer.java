package com.meli.marketplace_api.model;

import java.util.List;

public class Customer extends User implements IBuyer{

    private List<String> shippingAddresses;

    public Customer(Long id, String name, String email, String phoneNumber, List<String> shippingAddresses) {

        if (shippingAddresses == null || shippingAddresses.isEmpty()) throw new IllegalArgumentException("La lista de direcciones de envio no puede ser nula o vacia");

        super(id, name, email, phoneNumber);
        
        this.shippingAddresses = shippingAddresses;

    }

    public List<String> getShippingAddresses() {
        return shippingAddresses;
    }

    public void addShippingAddress(String address) {
        if (address == null || address.isBlank()) throw new IllegalArgumentException("La direccion de envio no puede ser nula o vacia");
        this.shippingAddresses.add(address);
    }

    @Override
    public void purchaseProduct(Long productId, Integer quantity) {

        if (productId == null) throw new IllegalArgumentException("El ID del producto no puede ser nulo");
        if (quantity == null || quantity <= 0) throw new IllegalArgumentException("La cantidad no puede ser nula, cero o negativa");

        System.out.println("El cliente " + getName() + " ha comprado " + quantity + " unidades del producto con ID: " + productId);

    }
    
}
