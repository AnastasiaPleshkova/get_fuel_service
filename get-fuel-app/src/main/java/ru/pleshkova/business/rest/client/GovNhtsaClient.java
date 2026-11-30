package ru.pleshkova.business.rest.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import ru.pleshkova.business.rest.dto.NhtsaResponse;
import ru.pleshkova.infrastructure.configuration.properties.RestProperties;

@Service
public class GovNhtsaClient {

    private final RestClient restClient;

    public GovNhtsaClient(
            RestClient.Builder builder,
            RestProperties restProperties
    ) {
        this.restClient = builder
                .baseUrl(restProperties.modelApi().url())
                .build();
    }

    public NhtsaResponse getAllMakes() {
        return restClient.get()
                .uri("/api/vehicles/GetAllMakes?format=json")
                .retrieve()
                .body(NhtsaResponse.class);
    }

    public NhtsaResponse getModelsByMakerId(int makerId) {
        return restClient.get()
                .uri("/api/vehicles/GetModelsForMakeId/{makerId}?format=json", makerId)
                .retrieve()
                .body(NhtsaResponse.class);
    }

}
