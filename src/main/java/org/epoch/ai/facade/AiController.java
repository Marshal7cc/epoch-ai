package org.epoch.ai.facade;

import lombok.RequiredArgsConstructor;
import org.epoch.ai.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Marshal
 * @since 2025/9/21
 */
@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class AiController {
    private final AiService aiService;

    @GetMapping("/chat")
    public String chat(@RequestParam(name = "message") String message) {
        return aiService.generate(message);
    }

    @GetMapping("/chat-with-prompt")
    public String chatWithPrompt(@RequestParam(name = "message") String message) {
        return aiService.generateWithSystemPrompt(message);
    }
}
