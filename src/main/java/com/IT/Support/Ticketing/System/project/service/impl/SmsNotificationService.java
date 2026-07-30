package com.IT.Support.Ticketing.System.project.service.impl;


import org.springframework.stereotype.Service;

import com.IT.Support.Ticketing.System.project.service.NotificationService;

@Service("smsNotification") // هذا التطبيق الثاني
public class SmsNotificationService implements NotificationService {
	@Override
	public String sendNotification(String message) {
		return "📱 تم إرسال رسالة نصية: " + message;
	}
}