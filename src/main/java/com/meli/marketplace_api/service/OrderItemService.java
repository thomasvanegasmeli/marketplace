package com.meli.marketplace_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.OrderItemRequestDTO;
import com.meli.marketplace_api.dtos.OrderItemResponseDTO;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.OrderItem;
import com.meli.marketplace_api.model.Product;
import com.meli.marketplace_api.repository.OrderItemRepository;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final ProductService productService;

    public OrderItemService(OrderItemRepository orderItemRepository, ProductService productService) {
        this.orderItemRepository = orderItemRepository;
        this.productService = productService;
    }

    @Transactional(readOnly = true)
    public List<OrderItemResponseDTO> findAll() {
        return orderItemRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OrderItemResponseDTO findById(Long id) {
        return toResponse(getOrderItemOrThrow(id));
    }

    @Transactional
    public OrderItemResponseDTO create(OrderItemRequestDTO request) {
        return toResponse(orderItemRepository.save(createEntity(request)));
    }

    @Transactional
    public OrderItemResponseDTO update(Long id, OrderItemRequestDTO request) {
        OrderItem item = getOrderItemOrThrow(id);
        Product product = productService.getProductOrThrow(request.productId());

        item.setProduct(product);
        item.setQuantity(request.quantity());

        return toResponse(orderItemRepository.save(item));
    }

    @Transactional
    public void delete(Long id) {
        orderItemRepository.delete(getOrderItemOrThrow(id));
    }

    OrderItem createEntity(OrderItemRequestDTO request) {
        Product product = productService.getProductOrThrow(request.productId());
        return new OrderItem(product, request.quantity());
    }

    OrderItemResponseDTO toResponse(OrderItem item) {
        return new OrderItemResponseDTO(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getUnitPrice(),
                item.getQuantity(),
                item.getSubtotal());
    }

    private OrderItem getOrderItemOrThrow(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item de orden no encontrado con id: " + id));
    }
}
