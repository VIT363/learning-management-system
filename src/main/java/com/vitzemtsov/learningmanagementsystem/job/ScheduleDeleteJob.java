package com.vitzemtsov.learningmanagementsystem.job;

import com.vitzemtsov.learningmanagementsystem.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class ScheduleDeleteJob {

    private final ScheduleService scheduleService;

    @Scheduled(cron = "${app.scheduler.cron:0 0 3 * * ?}")
    public void deleteOldSchedules() {
        log.info("Запуск задачи по удалению старых расписаний");
        try {
            scheduleService.deleteOldSchedules();
            log.info("Старые расписания успешно удалены");
        } catch (Exception e) {
            log.error("Ошибка при удалении старых расписаний", e);
        }
    }
}