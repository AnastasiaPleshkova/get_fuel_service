package ru.pleshkova.business.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class CountryDto {

    private List<CountryInfo> records;

    @Data
    public static class CountryInfo {
        private long id;
        @JsonProperty("ID_NUMBER")
        private String idNumber;
        @JsonProperty("NAME_SHORT")
        private String name;
        @JsonProperty("NAME_FULL")
        private String fullName;
        @JsonProperty("A2")
        private String a2;
        @JsonProperty("A3")
        private String a3;
    }
}
