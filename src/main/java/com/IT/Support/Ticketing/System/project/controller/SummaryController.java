package com.IT.Support.Ticketing.System.project.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;

@RestController
@RequestMapping("/api/summary")
public class SummaryController {

	@Autowired
	private EntityManager entityManager;

	@GetMapping("/tickets")
	@PreAuthorize("hasRole('ADMIN')") // حماية نقطة الملخص للإدمن فقط
	public ResponseEntity<Map<String, Long>> getTicketSummary() {
		Query query = entityManager.createQuery("SELECT t.status, COUNT(t) FROM Ticket t GROUP BY t.status");

		List<Object[]> results = query.getResultList();
		Map<String, Long> summary = new HashMap<>();

		for (Object[] result : results) {
			summary.put((String) result[0], (Long) result[1]);
		}

		return ResponseEntity.ok(summary);
	}
}