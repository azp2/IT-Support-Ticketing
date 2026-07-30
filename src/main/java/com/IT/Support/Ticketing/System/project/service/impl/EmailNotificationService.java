package com.IT.Support.Ticketing.System.project.service.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.IT.Support.Ticketing.System.project.service.NotificationService;

// التطبيق الافتراضي (@Primary) لواجهة NotificationService: يُحقن تلقائيًا أينما لم يُحدد @Qualifier
@Primary
@Service("emailNotification")
public class EmailNotificationService implements NotificationService {

	@Override
	public String sendNotification(String message) {
		return "\uD83D\uDCE7 تم إرسال إيميل: " + message;
	}
}
