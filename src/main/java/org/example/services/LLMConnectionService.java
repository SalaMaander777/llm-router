package org.example.services;

import org.example.dto.LLMRequest;
import org.example.entity.LLMModel;
import org.example.dto.Promt;

public class LLMConnectionService {
    LLMModel model;
    public LLMConnectionService(LLMModel model) {
        this.model = model;
    }



    public String getAnswer(Promt promt){
        String apiKey = promt.client().getApiKey();
        String message = promt.text();
        return sendMessage(new LLMRequest());

    }

    public String sendMessage(LLMRequest request){
        return "";
    }


}
