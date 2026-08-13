package com.meli.marketplace_api.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.model.Category;
import com.meli.marketplace_api.model.Customer;
import com.meli.marketplace_api.model.Order;
import com.meli.marketplace_api.model.OrderItem;
import com.meli.marketplace_api.model.Product;
import com.meli.marketplace_api.model.Seller;

@SpringBootTest
@Transactional
class OrderPersistenceTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SellerRepository sellerRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    private Customer customer;
    private Product product;

    @BeforeEach
    void setUp() {
        customer = customerRepository.save(new Customer(
                "Ana Perez",
                "ana@example.com",
                "3001234567",
                List.of("Calle 10 # 20-30")));
        Seller seller = sellerRepository.save(new Seller(
                "Tienda Uno",
                "tienda@example.com",
                "3007654321"));
        Category category = categoryRepository.save(new Category("Tecnologia", "Productos de tecnologia"));
        product = productRepository.save(new Product(
                "Teclado",
                new BigDecimal("125.50"),
                10,
                seller,
                category));
    }

    @Test
    void shouldPersistAnOrderItem() {
        OrderItem saved = orderItemRepository.saveAndFlush(new OrderItem(product, 2));

        OrderItem found = orderItemRepository.findById(saved.getId()).orElseThrow();

        assertEquals(new BigDecimal("251.00"), found.getSubtotal());
    }

    @Test
    void shouldPersistAnOrderAndCascadeItsItems() {
        Order order = new Order(
                customer,
                "Calle 10 # 20-30",
                List.of(new OrderItem(product, 2)));

        Order saved = orderRepository.saveAndFlush(order);

        Order found = orderRepository.findById(saved.getId()).orElseThrow();
        assertEquals(1, found.getItems().size());
        assertEquals(new BigDecimal("251.00"), found.getTotal());
    }

    @Test
    void shouldDeleteItemsWhenOrderIsDeleted() {
        Order saved = orderRepository.saveAndFlush(new Order(
                customer,
                "Calle 10 # 20-30",
                List.of(new OrderItem(product, 2))));
        Long itemId = saved.getItems().getFirst().getId();

        orderRepository.delete(saved);
        orderRepository.flush();

        assertFalse(orderItemRepository.existsById(itemId));
    }
}
