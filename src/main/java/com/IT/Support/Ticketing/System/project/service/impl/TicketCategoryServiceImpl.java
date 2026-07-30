package com.IT.Support.Ticketing.System.project.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import com.IT.Support.Ticketing.System.project.exception.ResourceNotFoundException;
import com.IT.Support.Ticketing.System.project.repository.TicketCategoryRepository;
import com.IT.Support.Ticketing.System.project.service.TicketCategoryService;

@Service
public class TicketCategoryServiceImpl implements TicketCategoryService {

    private final TicketCategoryRepository categoryRepository;

    public TicketCategoryServiceImpl(TicketCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public TicketCategory createCategory(TicketCategory category) {
        if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
            throw new RuntimeException("Category name already exists: " + category.getName());
        }
        return categoryRepository.save(category);
    }

    @Override
    public TicketCategory getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    @Override
    public List<TicketCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public TicketCategory updateCategory(Long id, TicketCategory categoryDetails) {
        TicketCategory existing = getCategoryById(id);
        if (categoryDetails.getName() != null && !categoryDetails.getName().equalsIgnoreCase(existing.getName())
                && categoryRepository.existsByNameIgnoreCase(categoryDetails.getName())) {
            throw new RuntimeException("Category name already exists: " + categoryDetails.getName());
        }
        existing.setName(categoryDetails.getName());
        existing.setDescription(categoryDetails.getDescription());
        return categoryRepository.save(existing);
    }

    @Override
    public TicketCategory updateCategoryDescription(Long id, String description) {
        TicketCategory existing = getCategoryById(id);
        existing.setDescription(description);
        return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }
}