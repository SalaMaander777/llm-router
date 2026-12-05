package org.example.services;

import org.example.entity.LLMModel;
import org.example.dto.Promt;

public class RouterService {
   private final Promt request;
    public RouterService(Promt request) {
        this.request = request;
    }

    public void route(){
        LLMModel model = request.model();

    }


}
