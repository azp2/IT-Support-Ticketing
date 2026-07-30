package com.IT.Support.Ticketing.System.project.service;

import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import java.util.List;

public interface TicketCategoryService {
    TicketCategory createCategory(TicketCategory category);
    TicketCategory getCategoryById(Long id);
    List<TicketCategory> getAllCategories();
    TicketCategory updateCategory(Long id, TicketCategory categoryDetails);
    void deleteCategory(Long id);
}