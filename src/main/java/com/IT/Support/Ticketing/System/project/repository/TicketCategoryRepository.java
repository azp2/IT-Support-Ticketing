package com.IT.Support.Ticketing.System.project.repository;

import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketCategoryRepository extends JpaRepository<TicketCategory, Long> {

    boolean existsByNameIgnoreCase(String name);
}