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

import com.meli.marketplace_api.dtos.SellerRequestDTO;
import com.meli.marketplace_api.dtos.SellerResponseDTO;
import com.meli.marketplace_api.service.SellerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/sellers")
public class SellerController {

    private final SellerService sellerService;

    public SellerController(SellerService sellerService) {
        this.sellerService = sellerService;
    }

    @GetMapping
    public List<SellerResponseDTO> findAll() {
        return sellerService.findAll();
    }

    @GetMapping("/{id}")
    public SellerResponseDTO findById(@PathVariable Long id) {
        return sellerService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SellerResponseDTO create(@Valid @RequestBody SellerRequestDTO request) {
        return sellerService.create(request);
    }

    @PutMapping("/{id}")
    public SellerResponseDTO update(@PathVariable Long id, @Valid @RequestBody SellerRequestDTO request) {
        return sellerService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        sellerService.delete(id);
    }
}