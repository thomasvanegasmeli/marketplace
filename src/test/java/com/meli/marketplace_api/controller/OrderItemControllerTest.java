package com.meli.marketplace_api.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.meli.marketplace_api.dtos.OrderItemRequestDTO;
import com.meli.marketplace_api.dtos.OrderItemResponseDTO;
import com.meli.marketplace_api.service.OrderItemService;

@ExtendWith(MockitoExtension.class)
class OrderItemControllerTest {

    @Mock
    private OrderItemService orderItemService;

    private OrderItemController orderItemController;

    @BeforeEach
    void setUp() {
        orderItemController = new OrderItemController(orderItemService);
    }

    @Test
    void shouldDelegateCreationToService() {
        OrderItemRequestDTO request = new OrderItemRequestDTO(1L, 2);
        OrderItemResponseDTO expected = new OrderItemResponseDTO(
                1L, 1L, "Teclado", new BigDecimal("125.50"), 2, new BigDecimal("251.00"));
        when(orderItemService.create(request)).thenReturn(expected);

        assertEquals(expected, orderItemController.create(request));
    }

    @Test
    void shouldDelegateFindAllToService() {
        when(orderItemService.findAll()).thenReturn(List.of());

        assertEquals(List.of(), orderItemController.findAll());
    }

    @Test
    void shouldDelegateDeletionToService() {
        orderItemController.delete(1L);

        verify(orderItemService).delete(1L);
    }
}
