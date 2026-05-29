package com.example.minha_api.service;

import com.example.minha_api.dto.AssistantResponse;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class BudgetAssistantService {

    private final SpeechService speechService;

    private final BudgetAIService aiService;

    public BudgetAssistantService(
            SpeechService speechService,
            BudgetAIService aiService
    ) {

        this.speechService = speechService;
        this.aiService = aiService;
    }

    public AssistantResponse process(MultipartFile audioFile) {

        String transcript =
                speechService.transcribe(audioFile);

        String aiResponse =
                aiService.analyzeBudget(transcript);

        return new AssistantResponse(
                transcript,
                aiResponse
        );
    }
}