package ru.pleshkova.business.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class NhtsaResponse {
    Integer count;
    String message;
    @JsonProperty("Results")
    List<CarInfoResponse> results;
}
