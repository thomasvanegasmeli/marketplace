package com.meli.marketplace_api.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

class OrderTest {

    @Test
    void shouldCreateAnOrderWithOneOrMoreItems() {
        Customer customer = TestDomainFactory.customer();
        OrderItem firstItem = new OrderItem(TestDomainFactory.product("Teclado", "100.00"), 2);
        OrderItem secondItem = new OrderItem(TestDomainFactory.product("Mouse", "50.00"), 1);

        Order order = new Order(customer, "Calle 10 # 20-30", List.of(firstItem, secondItem));

        assertEquals(customer, order.getCustomer());
        assertEquals("Calle 10 # 20-30", order.getShippingAddress());
        assertEquals(2, order.getItems().size());
        assertEquals(new BigDecimal("250.00"), order.getTotal());
        assertTrue(order.getCreatedAt() != null);
    }

    @Test
    void shouldRejectAnOrderWithoutItems() {
        Customer customer = TestDomainFactory.customer();

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(customer, "Calle 10 # 20-30", List.of()));
    }

    @Test
    void shouldRejectNullCustomerOrBlankShippingAddress() {
        OrderItem item = new OrderItem(TestDomainFactory.product("Teclado", "100.00"), 1);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(null, "Calle 10 # 20-30", List.of(item)));
        assertThrows(
                IllegalArgumentException.class,
                () -> new Order(TestDomainFactory.customer(), " ", List.of(item)));
    }

    @Test
    void shouldNotAllowRemovingTheLastItem() {
        OrderItem item = new OrderItem(TestDomainFactory.product("Teclado", "100.00"), 1);
        Order order = new Order(TestDomainFactory.customer(), "Calle 10 # 20-30", List.of(item));

        assertThrows(IllegalStateException.class, () -> order.removeItem(item));
    }
}
