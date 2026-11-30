package ru.pleshkova.business.service.impl;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import ru.pleshkova.business.model.dto.CarMaker;
import ru.pleshkova.business.model.dto.CarModel;
import ru.pleshkova.business.rest.client.GovNhtsaClient;
import ru.pleshkova.business.rest.dto.CarInfoResponse;
import ru.pleshkova.business.service.ModelService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelServiceImpl implements ModelService {

    private final GovNhtsaClient client;

    @Override
    public List<CarMaker> getAllMakes() {

        return client.getAllMakes()
                .getResults()
                .stream()
                .map(ModelServiceImpl::createCarMaker)
                .toList();

    }

    @Override
    public List<CarModel> getModelsByMaker(Integer makerId) {
        return client.getAllMakes()
                .getResults()
                .stream()
                .map(ModelServiceImpl::createCarModel)
                .toList();

    }

    private static @NonNull CarMaker createCarMaker(CarInfoResponse maker) {
        return new CarMaker(maker.makeId(), maker.makeName());
    }

    private static @NonNull CarModel createCarModel(CarInfoResponse model) {
        return new CarModel(model.modelId(), model.modelName(), createCarMaker(model));
    }


}
