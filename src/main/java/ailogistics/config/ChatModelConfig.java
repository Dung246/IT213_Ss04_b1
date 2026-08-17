package ailogistics.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatModelConfig {

    @Bean
    public MockChatModel mockChatModel() {
        return new MockChatModel();
    }

    public static class MockChatModel {

        public String call(String prompt, String model) {
            return "[MOCK AI] Model " + model
                    + " received prompt: " + prompt;
        }
    }
}