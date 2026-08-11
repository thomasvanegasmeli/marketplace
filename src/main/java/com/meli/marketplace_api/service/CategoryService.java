package com.meli.marketplace_api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.meli.marketplace_api.dtos.CategoryRequestDTO;
import com.meli.marketplace_api.dtos.CategoryResponseDTO;
import com.meli.marketplace_api.exceptions.DuplicateResourceException;
import com.meli.marketplace_api.exceptions.ResourceNotFoundException;
import com.meli.marketplace_api.model.Category;
import com.meli.marketplace_api.repository.CategoryRepository;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponseDTO> findAll() {
        return categoryRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CategoryResponseDTO findById(Long id) {
        Category category = getCategoryOrThrow(id);
        return toResponse(category);
    }

    @Transactional
    public CategoryResponseDTO create(CategoryRequestDTO request) {
        validateUniqueName(request.name(), null);
        Category category = new Category(request.name(), request.description());
        return toResponse(categoryRepository.save(category));
    }

    @Transactional
    public CategoryResponseDTO update(Long id, CategoryRequestDTO request) {
        Category category = getCategoryOrThrow(id);
        validateUniqueName(request.name(), id);

        category.setName(request.name());
        category.setDescription(request.description());

        return toResponse(categoryRepository.save(category));
    }

    @Transactional
    public void delete(Long id) {
        Category category = getCategoryOrThrow(id);
        categoryRepository.delete(category);
    }

    public Category getCategoryOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada con id: " + id));
    }

    private void validateUniqueName(String name, Long id) {
        boolean exists = (id == null)
                ? categoryRepository.existsByNameIgnoreCase(name)
                : categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id);

        if (exists) {
            throw new DuplicateResourceException("Ya existe una categoria con nombre: " + name);
        }
    }

    private CategoryResponseDTO toResponse(Category category) {
        return new CategoryResponseDTO(category.getId(), category.getName(), category.getDescription());
    }
}