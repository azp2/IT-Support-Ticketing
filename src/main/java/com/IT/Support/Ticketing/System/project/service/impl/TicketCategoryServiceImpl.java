package com.IT.Support.Ticketing.System.project.service.impl;

import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import com.IT.Support.Ticketing.System.project.repository.TicketCategoryRepository;
import com.IT.Support.Ticketing.System.project.service.TicketCategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketCategoryServiceImpl implements TicketCategoryService {

    private final TicketCategoryRepository categoryRepository;

    public TicketCategoryServiceImpl(TicketCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public TicketCategory createCategory(TicketCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public TicketCategory getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    @Override
    public List<TicketCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public TicketCategory updateCategory(Long id, TicketCategory categoryDetails) {
        TicketCategory existing = getCategoryById(id);
        existing.setName(categoryDetails.getName());
        existing.setDescription(categoryDetails.getDescription());
        return categoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}