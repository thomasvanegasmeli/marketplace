package com.meli.marketplace_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.ProductRequestDTO;
import com.meli.marketplace_api.dtos.ProductResponseDTO;
import com.meli.marketplace_api.exceptions.DuplicateResourceException;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Category;
import com.meli.marketplace_api.model.Product;
import com.meli.marketplace_api.model.Seller;
import com.meli.marketplace_api.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final SellerService sellerService;
    private final CategoryService categoryService;

    public ProductService(
            ProductRepository productRepository,
            SellerService sellerService,
            CategoryService categoryService) {
        this.productRepository = productRepository;
        this.sellerService = sellerService;
        this.categoryService = categoryService;
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> findAll() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public ProductResponseDTO findById(Long id) {
        return toResponse(getProductOrThrow(id));
    }

    @Transactional
    public ProductResponseDTO create(ProductRequestDTO request) {
        validateUniqueName(request.name(), null);

        Seller seller = sellerService.getSellerOrThrow(request.sellerId());
        Category category = categoryService.getCategoryOrThrow(request.categoryId());

        Product product = new Product(
                request.name(),
                request.price(),
                request.stock(),
                seller,
                category);

        seller.publishProduct(product);
        category.addProduct(product);

        return toResponse(productRepository.save(product));
    }

    @Transactional
    public ProductResponseDTO update(Long id, ProductRequestDTO request) {
        Product product = getProductOrThrow(id);
        validateUniqueName(request.name(), id);

        Seller seller = sellerService.getSellerOrThrow(request.sellerId());
        Category category = categoryService.getCategoryOrThrow(request.categoryId());

        product.setName(request.name());
        product.setPrice(request.price());
        product.setStock(request.stock());
        product.assignSeller(seller);
        product.assignCategory(category);

        return toResponse(productRepository.save(product));
    }

    @Transactional
    public void delete(Long id) {
        Product product = getProductOrThrow(id);
        productRepository.delete(product);
    }

    private Product getProductOrThrow(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
    }

    private void validateUniqueName(String name, Long id) {
        boolean exists = (id == null)
                ? productRepository.existsByNameIgnoreCase(name)
                : productRepository.existsByNameIgnoreCaseAndIdNot(name, id);

        if (exists) {
            throw new DuplicateResourceException("Ya existe un producto con nombre: " + name);
        }
    }

    private ProductResponseDTO toResponse(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.getSeller().getId(),
                product.getSeller().getName(),
                product.getCategory().getId(),
                product.getCategory().getName());
    }
}
