package com.meli.marketplace_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.meli.marketplace_api.dtos.OrderItemRequestDTO;
import com.meli.marketplace_api.dtos.OrderItemResponseDTO;
import com.meli.marketplace_api.service.OrderItemService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/order-items")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public List<OrderItemResponseDTO> findAll() {
        return orderItemService.findAll();
    }

    @GetMapping("/{id}")
    public OrderItemResponseDTO findById(@PathVariable Long id) {
        return orderItemService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderItemResponseDTO create(@Valid @RequestBody OrderItemRequestDTO request) {
        return orderItemService.create(request);
    }

    @PutMapping("/{id}")
    public OrderItemResponseDTO update(@PathVariable Long id, @Valid @RequestBody OrderItemRequestDTO request) {
        return orderItemService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        orderItemService.delete(id);
    }
}
