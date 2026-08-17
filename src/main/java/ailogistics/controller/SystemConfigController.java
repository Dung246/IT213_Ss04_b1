package ailogistics.controller;

import com.example.ailogistics.config.ChatModelConfig.MockChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/incident")
public class SystemConfigController {

    private final MockChatModel mockChatModel;

    @Value("${spring.application.name}")
    private String applicationName;

    @Value("${app.ai.environment}")
    private String environment;

    @Value("${app.ai.model}")
    private String model;

    @Value("${app.ai.provider}")
    private String provider;

    public SystemConfigController(MockChatModel mockChatModel) {
        this.mockChatModel = mockChatModel;
    }

    @GetMapping("/config")
    public Map<String, Object> getSystemConfig() {

        return Map.of(
                "application", applicationName,
                "environment", environment,
                "llmModel", model,
                "provider", provider,
                "status", "UP",
                "offlineMode", true
        );
    }

    @GetMapping("/test")
    public Map<String, Object> testAI() {

        String response = mockChatModel.call(
                "Phân tích sự cố giao hàng bị trễ",
                model
        );

        return Map.of(
                "model", model,
                "response", response
        );
    }
}