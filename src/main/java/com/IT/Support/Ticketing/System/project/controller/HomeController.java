package com.IT.Support.Ticketing.System.project.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

	// حقن الخاصية المخصصة المعرّفة في application.properties (ticket.system.welcome-message)
	@Value("${ticket.system.welcome-message}")
	private String welcomeMessage;

	@GetMapping("/")
	@ResponseBody
	public String home() {
		return "<h1>✅ كفو! تم تسجيل الدخول بنجاح.</h1>" + "<p>" + welcomeMessage + "</p>"
				+ "<p>عشان تشوف كل الـ APIs وتجربها، اضغط على الرابط تحت:</p>"
				+ "<a href='/swagger-ui/index.html'>👉 الدخول إلى واجهة Swagger (للتجربة)</a>";
	}
}