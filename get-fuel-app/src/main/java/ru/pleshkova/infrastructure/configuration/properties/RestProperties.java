package ru.pleshkova.infrastructure.configuration.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("rest")
public record RestProperties(

        int connectTimeout,
        int readTimeout,
        String url,
        ModelApi modelApi
) {
    public record ModelApi(String url) {
    }
}