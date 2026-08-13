package com.meli.marketplace_api.model;

import java.math.BigDecimal;
import java.util.List;

final class TestDomainFactory {

    private TestDomainFactory() {
    }

    static Customer customer() {
        return new Customer(
                "Ana Perez",
                "ana@example.com",
                "3001234567",
                List.of("Calle 10 # 20-30"));
    }

    static Product product(String name, String price) {
        Seller seller = new Seller("Tienda Uno", "tienda@example.com", "3007654321");
        Category category = new Category("Tecnologia " + name, "Productos de tecnologia");
        return new Product(name, new BigDecimal(price), 10, seller, category);
    }
}
