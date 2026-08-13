package com.meli.marketplace_api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.meli.marketplace_api.dtos.OrderItemRequestDTO;
import com.meli.marketplace_api.dtos.OrderRequestDTO;
import com.meli.marketplace_api.dtos.OrderResponseDTO;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Category;
import com.meli.marketplace_api.model.Customer;
import com.meli.marketplace_api.model.Order;
import com.meli.marketplace_api.model.OrderItem;
import com.meli.marketplace_api.model.Product;
import com.meli.marketplace_api.model.Seller;
import com.meli.marketplace_api.repository.OrderRepository;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CustomerService customerService;

    @Mock
    private OrderItemService orderItemService;

    private OrderService orderService;
    private Customer customer;
    private OrderItem item;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository, customerService, orderItemService);
        customer = new Customer(
                "Ana Perez",
                "ana@example.com",
                "3001234567",
                List.of("Calle 10 # 20-30"));
        Seller seller = new Seller("Tienda Uno", "tienda@example.com", "3007654321");
        Category category = new Category("Tecnologia", "Productos de tecnologia");
        Product product = new Product("Teclado", new BigDecimal("125.50"), 10, seller, category);
        item = new OrderItem(product, 2);
    }

    @Test
    void shouldCreateAnOrderWithItems() {
        OrderItemRequestDTO itemRequest = new OrderItemRequestDTO(1L, 2);
        OrderRequestDTO request = new OrderRequestDTO(
                1L,
                "Calle 10 # 20-30",
                List.of(itemRequest));
        when(customerService.getCustomerOrThrow(1L)).thenReturn(customer);
        when(orderItemService.createEntity(itemRequest)).thenReturn(item);
        when(orderRepository.save(org.mockito.ArgumentMatchers.any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrderResponseDTO response = orderService.create(request);

        assertEquals("Ana Perez", response.customerName());
        assertEquals(1, response.items().size());
        assertEquals(new BigDecimal("251.00"), response.total());
    }

    @Test
    void shouldFindAnOrderById() {
        Order order = new Order(customer, "Calle 10 # 20-30", List.of(item));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        OrderResponseDTO response = orderService.findById(1L);

        assertEquals("Ana Perez", response.customerName());
        assertEquals(new BigDecimal("251.00"), response.total());
    }

    @Test
    void shouldThrowWhenOrderDoesNotExist() {
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> orderService.findById(99L));
    }

    @Test
    void shouldDeleteAnExistingOrder() {
        Order order = new Order(customer, "Calle 10 # 20-30", List.of(item));
        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        orderService.delete(1L);

        verify(orderRepository).delete(order);
    }
}
