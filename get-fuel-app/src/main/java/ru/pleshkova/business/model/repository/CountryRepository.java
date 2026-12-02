package ru.pleshkova.business.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.pleshkova.business.model.entity.CarMaker;
import ru.pleshkova.business.model.entity.Country;

public interface CountryRepository extends JpaRepository<Country, Long> {
}
