# 1. استخدام صورة Java 17 كبيئة تشغيل
FROM eclipse-temurin:17-jdk-alpine

# 2. تحديد مجلد العمل داخل الحاوية
WORKDIR /app

# 3. نسخ ملف الـ JAR بعد بنائه بـ Maven إلى الحاوية
COPY target/*.jar app.jar

# 4. فتح المنفذ الخارجي للتطبيق (يطابق server.port=8081 في application.properties)
EXPOSE 8081

# 5. أمر تشغيل التطبيق
ENTRYPOINT ["java", "-jar", "app.jar"]