# 1. استخدام صورة Java 17 كبيئة تشغيل
FROM eclipse-temurin:17-jdk-alpine

# 2. تحديد مجلد العمل داخل الحاوية
WORKDIR /app

# 3. نسخ ملف الـ JAR بعد بنائه بـ Maven إلى الحاوية
COPY target/*.jar app.jar

# 4. فتح المنفذ الخارجي للتطبيق
EXPOSE 8080

# 5. أمر تشغيل التطبيق
ENTRYPOINT ["java", "-jar", "app.jar"]