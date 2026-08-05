package com.meli.marketplace_api.model;
import java.util.List;
import static java.util.Comparator.comparing;

public class Marketplace {

    private List<Seller> sellers;
    private List<Customer> customers;
    private List<Product> catalog;

    public Marketplace(List<Seller> sellers, List<Customer> customers, List<Product> catalog) {

        if (sellers == null) throw new IllegalArgumentException("La lista de vendedores no puede ser nula");
        if (customers == null) throw new IllegalArgumentException("La lista de clientes no puede ser nula");
        if (catalog == null) throw new IllegalArgumentException("La lista de productos no puede ser nula");

        this.sellers = sellers;
        this.customers = customers;
        this.catalog = catalog;

    }

    public List<Seller> getSellers() {
        return sellers;
    }

    public List<Customer> getCustomers() {
        return customers;
    }
    public List<Product> getCatalog() {
        return catalog;
    }

    // ¿Service?
    List<Product> getCheaperProducts() {

        return catalog.stream()
                .filter(Product::isAvailable)
                .sorted(comparing(Product::getPrice))
                .limit(3)
                .toList();
    }

}
