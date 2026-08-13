package com.meli.marketplace_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.OrderRequestDTO;
import com.meli.marketplace_api.dtos.OrderResponseDTO;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Customer;
import com.meli.marketplace_api.model.Order;
import com.meli.marketplace_api.model.OrderItem;
import com.meli.marketplace_api.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerService customerService;
    private final OrderItemService orderItemService;

    public OrderService(
            OrderRepository orderRepository,
            CustomerService customerService,
            OrderItemService orderItemService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.orderItemService = orderItemService;
    }

    @Transactional(readOnly = true)
    public List<OrderResponseDTO> findAll() {
        return orderRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public OrderResponseDTO findById(Long id) {
        return toResponse(getOrderOrThrow(id));
    }

    @Transactional
    public OrderResponseDTO create(OrderRequestDTO request) {
        Customer customer = customerService.getCustomerOrThrow(request.customerId());
        List<OrderItem> items = createItems(request);
        Order order = new Order(customer, request.shippingAddress(), items);
        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public OrderResponseDTO update(Long id, OrderRequestDTO request) {
        Order order = getOrderOrThrow(id);
        Customer customer = customerService.getCustomerOrThrow(request.customerId());

        order.setCustomer(customer);
        order.setShippingAddress(request.shippingAddress());
        order.setItems(createItems(request));

        return toResponse(orderRepository.save(order));
    }

    @Transactional
    public void delete(Long id) {
        orderRepository.delete(getOrderOrThrow(id));
    }

    private List<OrderItem> createItems(OrderRequestDTO request) {
        return request.items().stream().map(orderItemService::createEntity).toList();
    }

    private Order getOrderOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Orden no encontrada con id: " + id));
    }

    private OrderResponseDTO toResponse(Order order) {
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomer().getId(),
                order.getCustomer().getName(),
                order.getShippingAddress(),
                order.getCreatedAt(),
                order.getItems().stream().map(orderItemService::toResponse).toList(),
                order.getTotal());
    }
}
