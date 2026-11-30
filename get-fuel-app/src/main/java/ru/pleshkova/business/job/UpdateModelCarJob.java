package ru.pleshkova.business.job;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.pleshkova.business.model.dto.CarMaker;
import ru.pleshkova.business.model.dto.CarModel;
import ru.pleshkova.business.service.ModelService;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty("job.update-model-job.enabled")
public class UpdateModelCarJob {

    private final ModelService service;

    private static final String JOB_NAME = "'updateModelJob'";

    @Scheduled(cron = "#{@jobProperties.updateModelJob.cron}")
    @SchedulerLock(name = "updateModelJob")
    public void updateModelJob() {
        log.info("{}: start job at {}", JOB_NAME, LocalDateTime.now());

        List<CarMaker> allMakes = service.getAllMakes();
        System.out.println("allMakes: " + allMakes);
        // обновить все марки в БД (пометить удаленными те, что не нашлись)

        // выгрузить все марки из бд без удаленных
        // итерироваться по всем маркам


//        List<CarMaker> makers = service.getAllMakes();
//        List<List<CarModel>> list = makers.stream()
//                .map(maker -> service.getModelsByMaker(maker.getId()))
//                .toList();

        log.info("{}: end job at {}", JOB_NAME, LocalDateTime.now());
    }
}
