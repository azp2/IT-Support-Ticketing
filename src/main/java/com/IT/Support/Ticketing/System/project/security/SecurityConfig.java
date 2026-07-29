package com.IT.Support.Ticketing.System.project.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	// دالة تشفير كلمات المرور باستخدام BCrypt كما هو مطلوب
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// ربط الأمان بقاعدة البيانات لجلب المستخدمين والصلاحيات
	@Bean
	public UserDetailsManager userDetailsManager(DataSource dataSource) {
		return new JdbcUserDetailsManager(dataSource);
	}

	// إعداد الفلاتر والصلاحيات (مبدئياً بنقفلها ونفتحها حسب الأدوار)
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()) // إيقاف الحماية مؤقتاً لتسهيل التعامل مع الـ APIs في Postman
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/summary/**").hasRole("ADMIN") // الإدمن فقط
																										// يشوف الملخص
						.requestMatchers("/api/ticket-categories/**").hasAnyRole("ADMIN", "SUPPORT_AGENT") // الإدمن
																											// والدعم
																											// הפني
						.requestMatchers("/api/tickets/**").hasAnyRole("ADMIN", "SUPPORT_AGENT", "EMPLOYEE") // الكل
																												// يقدر
																												// يرفع
																												// تذاكر
						.requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll() // السماح لواجهة Swagger
																							// بالعمل
						.anyRequest().authenticated())
				.httpBasic(basic -> {
				}) // تفعيل تسجيل الدخول الأساسي لـ Postman
				.exceptionHandling(exception -> exception.accessDeniedPage("/403") // توجيه المحاولات المرفوضة (استجابة
																					// 403)
				);

		return http.build();
	}
}