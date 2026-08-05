package com.meli.marketplace_api.model;
import java.util.List;
import java.util.ArrayList;

public class Seller extends User{

    private List<Product> products;

    public Seller(Long id, String businessName, String email, String phoneNumber, List<Product> products) {

        super(id, businessName, email, phoneNumber);

        this.products = new ArrayList<>(products);

    }

    public List<Product> getProducts() {
        return products; // ¿Utilizar mejor un ForEach?
    }
    
}
