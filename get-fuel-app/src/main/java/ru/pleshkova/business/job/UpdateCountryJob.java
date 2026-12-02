package ru.pleshkova.business.job;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.pleshkova.business.model.dto.CountryDto;
import ru.pleshkova.business.model.entity.Country;
import ru.pleshkova.business.model.repository.CountryRepository;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty("job.update-country-job.enabled")
public class UpdateCountryJob {

    private final CountryRepository countryRepository;
    private final ObjectMapper objectMapper;

    private static final String JOB_NAME = "'updateCountryJob'";
    private static final String COUNTRY_FILE_PATH = "job_data/countryList.json";

    @Scheduled(initialDelay = 1, timeUnit = TimeUnit.MINUTES)
    @SchedulerLock(name = "updateCountryJob")
    public void updateCountryJob() {
        log.info("{}: start job at {}", JOB_NAME, LocalDateTime.now());
        log.info("Рабочая директория: {}", System.getProperty("user.dir"));

        if (countryRepository.count() != 0) {
            log.info("Справочник стран уже загружен");
            return;
        }

        ClassPathResource resource = new ClassPathResource(COUNTRY_FILE_PATH);
        try (InputStream inputStream = resource.getInputStream()) {
            CountryDto countryDto = objectMapper.readValue(inputStream, CountryDto.class);
            List<Country> list = countryDto.getRecords()
                    .stream()
                    .map(this::mapToCountry)
                    .toList();
            List<Country> countries = countryRepository.saveAll(list);
            log.info("Справочник стран загружен: {} штук", countries.size());

        } catch (IOException e) {
            log.error("Произошла ошибка во время чтения файла справочника стран {}", e.getMessage());
        }

        log.info("{}: end job at {}", JOB_NAME, LocalDateTime.now());
    }

    private Country mapToCountry(CountryDto.CountryInfo info) {
        Country country = new Country();

        country.setIso(info.getIdNumber());
        String countryName = "%s%s".formatted(info.getName().charAt(0),
                info.getName().substring(1).toLowerCase());
        country.setName(countryName);
        country.setFullName(info.getFullName());
        country.setAlfa2(info.getA2());
        country.setAlfa3(info.getA3());

        return country;
    }
}
