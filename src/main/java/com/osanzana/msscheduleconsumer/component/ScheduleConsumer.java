package com.osanzana.msscheduleconsumer.component;

import com.osanzana.msscheduleconsumer.dto.ScheduleUpdateDTO;
import com.osanzana.msscheduleconsumer.service.JsonFileService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ScheduleConsumer {
    private final JsonFileService service;

    public ScheduleConsumer(JsonFileService service) {
        this.service = service;
    }

    @RabbitListener(queues = "schedule.queue")
    public void receive(ScheduleUpdateDTO dto) throws IOException {
        service.saveSchedule(dto);
    }
}
