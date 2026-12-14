

package com.example.ai_text_summarizer;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SummarizeController {

    private final GeminiService geminiService;

    public SummarizeController(GeminiService geminiService) {
        this.geminiService = geminiService; //used dependency injection
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String text) {
        return geminiService.summarize(text);
    }
}
