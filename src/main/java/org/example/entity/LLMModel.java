package org.example.entity;

import java.math.BigDecimal;

public class LLMModel {
    private String name;
    private BigDecimal inputThousandTokenPrice;
    private BigDecimal outputThousandTokenPrice;
    public LLMModel(String name, BigDecimal inputThousandTokenPrice, BigDecimal outputThousandTokenPrice) {
        this.name = name;
        this.inputThousandTokenPrice = inputThousandTokenPrice;
        this.outputThousandTokenPrice = outputThousandTokenPrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getInputThousandTokenPrice() {
        return inputThousandTokenPrice;
    }

    public void setInputThousandTokenPrice(BigDecimal inputThousandTokenPrice) {
        this.inputThousandTokenPrice = inputThousandTokenPrice;
    }

    public BigDecimal getOutputThousandTokenPrice() {
        return outputThousandTokenPrice;
    }

    public void setOutputThousandTokenPrice(BigDecimal outputThousandTokenPrice) {
        this.outputThousandTokenPrice = outputThousandTokenPrice;
    }
}
