package ru.pleshkova.business.service;

import ru.pleshkova.business.model.dto.CarMaker;
import ru.pleshkova.business.model.dto.CarModel;

import java.util.List;

public interface ModelService {

    List<CarMaker> getAllMakes();

    List<CarModel> getModelsByMaker(Integer makerId);

}
