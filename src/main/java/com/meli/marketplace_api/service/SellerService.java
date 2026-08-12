package com.meli.marketplace_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.SellerRequestDTO;
import com.meli.marketplace_api.dtos.SellerResponseDTO;
import com.meli.marketplace_api.exceptions.DuplicateResourceException;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Seller;
import com.meli.marketplace_api.repository.SellerRepository;

@Service
public class SellerService {

    private final SellerRepository sellerRepository;

    public SellerService(SellerRepository sellerRepository) {
        this.sellerRepository = sellerRepository;
    }

    @Transactional(readOnly = true)
    public List<SellerResponseDTO> findAll() {
        return sellerRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SellerResponseDTO findById(Long id) {
        return toResponse(getSellerOrThrow(id));
    }

    @Transactional
    public SellerResponseDTO create(SellerRequestDTO request) {
        validateUniqueEmail(request.email(), null);
        Seller seller = new Seller(request.name(), request.email(), request.phoneNumber());
        return toResponse(sellerRepository.save(seller));
    }

    @Transactional
    public SellerResponseDTO update(Long id, SellerRequestDTO request) {
        Seller seller = getSellerOrThrow(id);
        validateUniqueEmail(request.email(), id);

        seller.setName(request.name());
        seller.setEmail(request.email());
        seller.setPhoneNumber(request.phoneNumber());

        return toResponse(sellerRepository.save(seller));
    }

    @Transactional
    public void delete(Long id) {
        Seller seller = getSellerOrThrow(id);
        sellerRepository.delete(seller);
    }

    public Seller getSellerOrThrow(Long id) {
        return sellerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vendedor no encontrado con id: " + id));
    }

    private void validateUniqueEmail(String email, Long id) {
        boolean exists = (id == null)
                ? sellerRepository.existsByEmailIgnoreCase(email)
                : sellerRepository.existsByEmailIgnoreCaseAndIdNot(email, id);

        if (exists) {
            throw new DuplicateResourceException("Ya existe un vendedor con email: " + email);
        }
    }

    private SellerResponseDTO toResponse(Seller seller) {
        List<Long> productIds = seller.getProducts().stream().map(product -> product.getId()).toList();
        return new SellerResponseDTO(
                seller.getId(),
                seller.getName(),
                seller.getEmail(),
                seller.getPhoneNumber(),
                productIds);
    }
}