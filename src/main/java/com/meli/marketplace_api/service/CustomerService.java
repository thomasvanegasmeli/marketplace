package com.meli.marketplace_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.CustomerRequestDTO;
import com.meli.marketplace_api.dtos.CustomerResponseDTO;
import com.meli.marketplace_api.exceptions.DuplicateResourceException;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Customer;
import com.meli.marketplace_api.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public List<CustomerResponseDTO> findAll() {
        return customerRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CustomerResponseDTO findById(Long id) {
        return toResponse(getCustomerOrThrow(id));
    }

    @Transactional
    public CustomerResponseDTO create(CustomerRequestDTO request) {
        validateUniqueEmail(request.email(), null);
        Customer customer = new Customer(
                request.name(),
                request.email(),
                request.phoneNumber(),
                request.shippingAddresses());
        return toResponse(customerRepository.save(customer));
    }

    @Transactional
    public CustomerResponseDTO update(Long id, CustomerRequestDTO request) {
        Customer customer = getCustomerOrThrow(id);
        validateUniqueEmail(request.email(), id);

        customer.setName(request.name());
        customer.setEmail(request.email());
        customer.setPhoneNumber(request.phoneNumber());
        customer.setShippingAddresses(request.shippingAddresses());

        return toResponse(customerRepository.save(customer));
    }

    @Transactional
    public void delete(Long id) {
        Customer customer = getCustomerOrThrow(id);
        customerRepository.delete(customer);
    }

    private Customer getCustomerOrThrow(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + id));
    }

    private void validateUniqueEmail(String email, Long id) {
        boolean exists = (id == null)
                ? customerRepository.existsByEmailIgnoreCase(email)
                : customerRepository.existsByEmailIgnoreCaseAndIdNot(email, id);

        if (exists) {
            throw new DuplicateResourceException("Ya existe un cliente con email: " + email);
        }
    }

    private CustomerResponseDTO toResponse(Customer customer) {
        return new CustomerResponseDTO(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                new ArrayList<>(customer.getShippingAddresses()));
    }
}