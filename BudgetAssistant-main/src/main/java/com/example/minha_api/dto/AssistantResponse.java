package com.example.minha_api.dto;

public record AssistantResponse(
        String transcription,
        String aiResponse
) {}