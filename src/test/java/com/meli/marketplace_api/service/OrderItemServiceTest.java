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
import com.meli.marketplace_api.dtos.OrderItemResponseDTO;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Category;
import com.meli.marketplace_api.model.OrderItem;
import com.meli.marketplace_api.model.Product;
import com.meli.marketplace_api.model.Seller;
import com.meli.marketplace_api.repository.OrderItemRepository;

@ExtendWith(MockitoExtension.class)
class OrderItemServiceTest {

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private ProductService productService;

    private OrderItemService orderItemService;
    private Product product;

    @BeforeEach
    void setUp() {
        orderItemService = new OrderItemService(orderItemRepository, productService);
        Seller seller = new Seller("Tienda Uno", "tienda@example.com", "3007654321");
        Category category = new Category("Tecnologia", "Productos de tecnologia");
        product = new Product("Teclado", new BigDecimal("125.50"), 10, seller, category);
    }

    @Test
    void shouldCreateAnOrderItem() {
        OrderItemRequestDTO request = new OrderItemRequestDTO(1L, 2);
        when(productService.getProductOrThrow(1L)).thenReturn(product);
        when(orderItemRepository.save(org.mockito.ArgumentMatchers.any(OrderItem.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        OrderItemResponseDTO response = orderItemService.create(request);

        assertEquals("Teclado", response.productName());
        assertEquals(2, response.quantity());
        assertEquals(new BigDecimal("251.00"), response.subtotal());
    }

    @Test
    void shouldFindAllOrderItems() {
        when(orderItemRepository.findAll()).thenReturn(List.of(new OrderItem(product, 1)));

        List<OrderItemResponseDTO> response = orderItemService.findAll();

        assertEquals(1, response.size());
        assertEquals("Teclado", response.getFirst().productName());
    }

    @Test
    void shouldThrowWhenOrderItemDoesNotExist() {
        when(orderItemRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> orderItemService.findById(99L));
    }

    @Test
    void shouldDeleteAnExistingOrderItem() {
        OrderItem item = new OrderItem(product, 1);
        when(orderItemRepository.findById(1L)).thenReturn(Optional.of(item));

        orderItemService.delete(1L);

        verify(orderItemRepository).delete(item);
    }
}
