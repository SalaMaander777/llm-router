package org.example.entity;

public class Client {
    private final long  id;
    private String apiKey;
    private int tokenLimit;
    private boolean isActive;

    public Client(long id, String apiKey, int tokenLimit, boolean isActive) {
        if(apiKey == null) {
            throw new IllegalArgumentException("apiKey cannot be null");
        }
        if(tokenLimit < 0) {
            throw new IllegalArgumentException("tokenLimit cannot be negative");
        }
        if(apiKey.isBlank()) {
            throw new IllegalArgumentException("apiKey cannot be empty");
        }

        this.id = id;
        this.apiKey = apiKey;
        this.tokenLimit = tokenLimit;
        this.isActive = isActive;
    }

    public long getId() {
        return id;
    }
    public String getApiKey() {
        return apiKey;
    }
    public int getTokenLimit() {
        return tokenLimit;
    }
    public boolean isActive() {
        return isActive;
    }
    public void setActive(boolean active) {
        isActive = active;
    }
    public void setTokenLimit(int tokenLimit) {
        if (tokenLimit < 0) {
            throw new IllegalArgumentException("tokenLimit cannot be negative");
        }
        this.tokenLimit = tokenLimit;
    }
    public void setApiKey(String apiKey) {
        if(apiKey == null) {
            throw new IllegalArgumentException("apiKey cannot be null");
        }
        if(apiKey.isBlank()) {
            throw new IllegalArgumentException("apiKey cannot be empty");
        }
        this.apiKey = apiKey;
    }

}
