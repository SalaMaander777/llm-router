package org.example.dto;

import org.example.entity.Client;
import org.example.entity.LLMModel;

public record Promt(
        LLMModel model,
        Client client,
        String text
) {
}
