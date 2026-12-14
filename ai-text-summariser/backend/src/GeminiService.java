
package com.example.ai_text_summarizer;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient; //restclient is used to send HTTP request

import java.util.List;
import java.util.Map;

//service anotation is used to tell spring that this class contains bussiness logic
@Service
public class GeminiService {
    
    //to read api key
    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    public String summarize(String text) {

        Map<String, Object> requestBody = Map.of(
            "model", "gemini-3.5-flash-lite",
            "input", "Summarize this text clearly and briefly: " + text
        );

        Map response = restClient.post()
            .uri("https://generativelanguage.googleapis.com/v1beta/interactions")
            .header("x-goog-api-key", apiKey)
            .contentType(MediaType.APPLICATION_JSON) //data is in JSON format
            .body(requestBody)
            .retrieve()
            .body(Map.class);

        List<Map<String, Object>> steps =
            (List<Map<String, Object>>) response.get("steps");

        for (Map<String, Object> step : steps) {

            if ("model_output".equals(step.get("type"))) {

                List<Map<String, Object>> content =
                    (List<Map<String, Object>>) step.get("content");

                for (Map<String, Object> item : content) {
                    if ("text".equals(item.get("type"))) {
                        return (String) item.get("text");
                    }
                }
            }
        }
        //if code does not foud any output it sends no summary from gemini
        return "No summary generated.";
    }
}

