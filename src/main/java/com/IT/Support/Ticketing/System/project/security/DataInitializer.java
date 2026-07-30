package com.IT.Support.Ticketing.System.project.security;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;

import com.IT.Support.Ticketing.System.project.entity.Employee;
import com.IT.Support.Ticketing.System.project.entity.Ticket;
import com.IT.Support.Ticketing.System.project.entity.TicketCategory;
import com.IT.Support.Ticketing.System.project.entity.TicketComment;
import com.IT.Support.Ticketing.System.project.entity.TicketPriority;
import com.IT.Support.Ticketing.System.project.repository.EmployeeRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketCategoryRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketCommentRepository;
import com.IT.Support.Ticketing.System.project.repository.TicketRepository;

@Configuration
public class DataInitializer {

	@Bean
	@Order(1)
	public CommandLineRunner initDefaultUsers(UserDetailsManager userDetailsManager, PasswordEncoder passwordEncoder) {
		return args -> {
			// يفحص إذا حساب الإدمن موجود، إذا مو موجود ينشئ الحسابات
			if (!userDetailsManager.userExists("admin_user")) {

				UserDetails admin = User.withUsername("admin_user").password(passwordEncoder.encode("password"))
						.roles("ADMIN").build();
				userDetailsManager.createUser(admin);

				UserDetails agent = User.withUsername("agent_ali").password(passwordEncoder.encode("password"))
						.roles("SUPPORT_AGENT").build();
				userDetailsManager.createUser(agent);

				UserDetails emp = User.withUsername("emp_khalid").password(passwordEncoder.encode("password"))
						.roles("EMPLOYEE").build();
				userDetailsManager.createUser(emp);

				UserDetails emp2 = User.withUsername("emp_sara").password(passwordEncoder.encode("password"))
						.roles("EMPLOYEE").build();
				userDetailsManager.createUser(emp2);

				System.out.println("✅ تم إنشاء المستخدمين الافتراضيين بنجاح!");
			}
		};
	}

	// بيانات تجريبية لكيانات العمل (كانت غير موجودة إطلاقًا سابقًا، فقط مستخدمو الأمان كانوا يُزرعون)
	@Bean
	@Order(2)
	public CommandLineRunner initSampleBusinessData(EmployeeRepository employeeRepository,
			TicketCategoryRepository categoryRepository, TicketRepository ticketRepository,
			TicketCommentRepository commentRepository) {
		return args -> {
			if (employeeRepository.count() > 0) {
				return; // البيانات موجودة مسبقًا، لا نكررها
			}

			Employee khalid = new Employee();
			khalid.setName("Khalid Al-Otaibi");
			khalid.setEmployeeNumber("EMP-1001");
			khalid.setEmail("khalid@company.com");
			khalid.setDepartment("Finance");
			khalid.setActive(true);
			khalid.setUsername("emp_khalid");
			employeeRepository.save(khalid);

			Employee sara = new Employee();
			sara.setName("Sara Al-Harbi");
			sara.setEmployeeNumber("EMP-1002");
			sara.setEmail("sara@company.com");
			sara.setDepartment("HR");
			sara.setActive(true);
			sara.setUsername("emp_sara");
			employeeRepository.save(sara);

			Employee ali = new Employee();
			ali.setName("Ali Al-Ghamdi");
			ali.setEmployeeNumber("EMP-1003");
			ali.setEmail("ali.agent@company.com");
			ali.setDepartment("IT Support");
			ali.setActive(true);
			ali.setUsername("agent_ali");
			employeeRepository.save(ali);

			TicketCategory network = new TicketCategory();
			network.setName("Network");
			network.setDescription("Issues with internet and local network");
			categoryRepository.save(network);

			TicketCategory hardware = new TicketCategory();
			hardware.setName("Hardware");
			hardware.setDescription("Issues with laptops, printers and devices");
			categoryRepository.save(hardware);

			TicketCategory software = new TicketCategory();
			software.setName("Software");
			software.setDescription("Issues with installed applications and licenses");
			categoryRepository.save(software);

			Ticket t1 = new Ticket();
			t1.setTitle("Cannot connect to office WiFi");
			t1.setDescription("Laptop cannot join the office wireless network since this morning.");
			t1.setPriority(TicketPriority.HIGH);
			t1.setEmployee(khalid);
			t1.setCategory(network);
			ticketRepository.save(t1);

			Ticket t2 = new Ticket();
			t2.setTitle("Printer out of toner");
			t2.setDescription("The 3rd floor printer needs a new toner cartridge.");
			t2.setPriority(TicketPriority.LOW);
			t2.setEmployee(sara);
			t2.setCategory(hardware);
			ticketRepository.save(t2);

			Ticket t3 = new Ticket();
			t3.setTitle("Excel license expired");
			t3.setDescription("Microsoft Office license shows expired on my machine.");
			t3.setPriority(TicketPriority.MEDIUM);
			t3.setEmployee(khalid);
			t3.setCategory(software);
			ticketRepository.save(t3);

			TicketComment c1 = new TicketComment();
			c1.setText("Please try restarting the router first.");
			c1.setAuthorName("agent_ali");
			c1.setTicket(t1);
			commentRepository.save(c1);

			System.out.println("✅ تم إدخال بيانات تجريبية (موظفين، تصنيفات، تذاكر، تعليق) بنجاح!");
		};
	}
}