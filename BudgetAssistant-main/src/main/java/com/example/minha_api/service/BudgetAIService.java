package com.example.minha_api.service;

import org.springframework.stereotype.Service;

@Service
public class BudgetAIService {

    public String analyzeBudget(
            String text
    ) {

        return """
                Texto recebido:

                %s

                Categoria estimada: Alimentação
                Sugestão: revisar gastos.
                """.formatted(text);

    }

}