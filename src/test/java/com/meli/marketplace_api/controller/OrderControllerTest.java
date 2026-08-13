package com.meli.marketplace_api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.meli.marketplace_api.dtos.OrderItemRequestDTO;
import com.meli.marketplace_api.dtos.OrderRequestDTO;
import com.meli.marketplace_api.dtos.OrderResponseDTO;
import com.meli.marketplace_api.service.OrderService;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {

    @Mock
    private OrderService orderService;

    private OrderController orderController;

    @BeforeEach
    void setUp() {
        orderController = new OrderController(orderService);
    }

    @Test
    void shouldDelegateCreationToService() {
        OrderRequestDTO request = new OrderRequestDTO(
                1L,
                "Calle 10 # 20-30",
                List.of(new OrderItemRequestDTO(1L, 2)));
        OrderResponseDTO expected = new OrderResponseDTO(
                1L,
                1L,
                "Ana Perez",
                "Calle 10 # 20-30",
                LocalDateTime.of(2026, 8, 13, 10, 0),
                List.of(),
                new BigDecimal("251.00"));
        when(orderService.create(request)).thenReturn(expected);

        assertEquals(expected, orderController.create(request));
    }

    @Test
    void shouldDelegateFindAllToService() {
        when(orderService.findAll()).thenReturn(List.of());

        assertEquals(List.of(), orderController.findAll());
    }

    @Test
    void shouldDelegateDeletionToService() {
        orderController.delete(1L);

        verify(orderService).delete(1L);
    }
}
