package tn.esprit.internship.Services;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.List;
import java.util.Map;

@Service
public class GroqAiService {

    private final WebClient wc;

    public GroqAiService(WebClient groqWebClient) {
        this.wc = groqWebClient;
    }

    public String chat(List<Map<String, String>> messages, String model) {
        try {
            Map<String, Object> payload = Map.of(
                    "model", model,
                    "messages", messages,
                    "temperature", 0.7,
                    "max_tokens", 1024
            );

            JsonNode resp = wc.post()
                    .uri("/chat/completions")
                    .bodyValue(payload)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            // Better error handling and response parsing
            if (resp == null) {
                return "Error: No response from AI service";
            }

            if (resp.has("error")) {
                return "Error: " + resp.path("error").path("message").asText();
            }

            if (!resp.has("choices") || !resp.path("choices").isArray() || resp.path("choices").size() == 0) {
                return "Error: Invalid response format from AI service";
            }

            JsonNode firstChoice = resp.path("choices").get(0);
            if (!firstChoice.has("message") || !firstChoice.path("message").has("content")) {
                return "Error: No content in AI response";
            }

            return firstChoice.path("message").path("content").asText();

        } catch (WebClientResponseException e) {
            return "Error: " + e.getStatusCode() + " - " + e.getResponseBodyAsString();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}