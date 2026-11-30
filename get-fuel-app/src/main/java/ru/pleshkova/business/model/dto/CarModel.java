package ru.pleshkova.business.model.dto;

import lombok.Data;

@Data
public class CarModel {

    private final int id;
    private final String name;
    private final CarMaker maker;

}
