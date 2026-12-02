package ru.pleshkova.business.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.pleshkova.business.model.entity.CarMaker;
import ru.pleshkova.business.model.entity.FuelRecord;

public interface CarMakerRepository extends JpaRepository<CarMaker, Long> {
}
