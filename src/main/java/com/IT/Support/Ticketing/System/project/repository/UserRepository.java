package com.IT.Support.Ticketing.System.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IT.Support.Ticketing.System.project.entity.User;

// لاحظ أننا استوردنا كلاس User اللي سويناه فوق، تأكد من عمل Import له حسب مسار مشروعك
public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findByUsername(String username);
}