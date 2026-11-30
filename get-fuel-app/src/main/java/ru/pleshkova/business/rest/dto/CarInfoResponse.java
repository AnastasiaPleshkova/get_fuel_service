package ru.pleshkova.business.rest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CarInfoResponse(@JsonProperty("Make_ID") Integer makeId,
                              @JsonProperty("Make_Name") String makeName,
                              @JsonProperty("Model_ID") Integer modelId,
                              @JsonProperty("Model_Name") String modelName) {

}
