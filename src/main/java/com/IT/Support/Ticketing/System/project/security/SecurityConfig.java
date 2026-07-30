package com.IT.Support.Ticketing.System.project.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsManager userDetailsManager(DataSource dataSource) {
		return new JdbcUserDetailsManager(dataSource);
	}

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/summary/**").hasRole("ADMIN")

						// إدارة الموظفين محصورة على ADMIN و SUPPORT_AGENT فقط (كانت مفتوحة لأي مستخدم مسجل دخول)
						.requestMatchers("/api/employees/**").hasAnyRole("ADMIN", "SUPPORT_AGENT")

						.requestMatchers("/api/ticket-categories/**").hasAnyRole("ADMIN", "SUPPORT_AGENT")

						.requestMatchers("/api/tickets/**").hasAnyRole("ADMIN", "SUPPORT_AGENT", "EMPLOYEE")

						.requestMatchers("/ui/**").hasAnyRole("ADMIN", "SUPPORT_AGENT", "EMPLOYEE")

						.requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/actuator/**").permitAll()

						.anyRequest().authenticated())
				.httpBasic(basic -> {
				});

		return http.build();
	}
}