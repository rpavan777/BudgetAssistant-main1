package com.example.minha_api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SpeechService {

    public String transcribe(
            MultipartFile file
    ) {

        return "áudio recebido: "
                + file.getOriginalFilename();
    }

}