package com.meli.marketplace_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class OrderItemTest {

    @Test
    void shouldCreateAnItemUsingTheCurrentProductPrice() {
        Product product = TestDomainFactory.product("Teclado", "125.50");

        OrderItem item = new OrderItem(product, 2);

        assertEquals(product, item.getProduct());
        assertEquals(2, item.getQuantity());
        assertEquals(new BigDecimal("125.50"), item.getUnitPrice());
        assertEquals(new BigDecimal("251.00"), item.getSubtotal());
    }

    @Test
    void shouldRejectNullProduct() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(null, 1));
    }

    @Test
    void shouldRejectNonPositiveQuantity() {
        Product product = TestDomainFactory.product("Teclado", "125.50");

        assertThrows(IllegalArgumentException.class, () -> new OrderItem(product, 0));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem(product, -1));
    }

    @Test
    void shouldPreserveUnitPriceWhenProductPriceChanges() {
        Product product = TestDomainFactory.product("Teclado", "125.50");
        OrderItem item = new OrderItem(product, 1);

        product.setPrice(new BigDecimal("200.00"));

        assertEquals(new BigDecimal("125.50"), item.getUnitPrice());
    }
}
