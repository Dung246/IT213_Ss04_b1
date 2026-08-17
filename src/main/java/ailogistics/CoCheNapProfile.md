Luồng hoạt động:
Spring Boot start
│
▼
application.properties
│
│
├── spring.profiles.active=local
│
▼
application-local.properties
│
▼
app.ai.model=qwen2.5-coder:7b


Nếu chạy:--spring.profiles.active=cloud thì:
Spring Boot start
│
▼
application.properties
│
▼
--spring.profiles.active=cloud
│
▼
application-cloud.properties
│
▼
app.ai.model=gemini-2.5-flash

Spring Boot tự động tìm file:application-{profile}.properties
Ví dụ:
application-local.properties
application-cloud.properties
và nạp configuration tương ứng với profile đang active.