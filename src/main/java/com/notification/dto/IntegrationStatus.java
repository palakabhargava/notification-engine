package com.notification.dto;

public class IntegrationStatus {

    private boolean databaseConnected;
    private boolean kafkaConfigured;
    private boolean websocketEnabled;
    private boolean restApiAvailable;

    public boolean isDatabaseConnected() {
        return databaseConnected;
    }

    public void setDatabaseConnected(boolean databaseConnected) {
        this.databaseConnected = databaseConnected;
    }

    public boolean isKafkaConfigured() {
        return kafkaConfigured;
    }

    public void setKafkaConfigured(boolean kafkaConfigured) {
        this.kafkaConfigured = kafkaConfigured;
    }

    public boolean isWebsocketEnabled() {
        return websocketEnabled;
    }

    public void setWebsocketEnabled(boolean websocketEnabled) {
        this.websocketEnabled = websocketEnabled;
    }

    public boolean isRestApiAvailable() {
        return restApiAvailable;
    }

    public void setRestApiAvailable(boolean restApiAvailable) {
        this.restApiAvailable = restApiAvailable;
    }
}