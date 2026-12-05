package org.example.dto;

import org.example.entity.LLMModel;

public class LLMRequest {
    private String apiKey;
    private LLMModel model;
    private String message;
    //заголовки для посылки к апи модели это уровень сети, промт это то что идет внутри нашего сервиса от клинта
}
