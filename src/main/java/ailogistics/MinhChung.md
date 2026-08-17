Minh chứng local:
The following 1 profile is active: "local"
Nó chứng minh Spring Boot đang sử dụng: application-local.properties

Sau đó mở Postman:GET http://localhost:8080/api/v1/incident/config
Response:
{
"application": "ai-logistics-incident-reporter",
"environment": "local",
"llmModel": "qwen2.5-coder:7b",
"provider": "MockChatModel",
"status": "UP",
"offlineMode": true
}


Minh chứng cloud :
Dòng quan trọng:

The following 1 profile is active: "cloud"

Nó chứng minh Spring Boot đã chuyển sang:

application-cloud.properties

Postman vẫn gọi y nguyên URL:

GET http://localhost:8080/api/v1/incident/config

Response:

{
"application": "ai-logistics-incident-reporter",
"environment": "cloud",
"llmModel": "gemini-2.5-flash",
"provider": "MockChatModel",
"status": "UP",
"offlineMode": true
}