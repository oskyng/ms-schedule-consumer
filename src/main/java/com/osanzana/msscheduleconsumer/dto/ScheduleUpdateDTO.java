package com.osanzana.msscheduleconsumer.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ScheduleUpdateDTO {
    private String vehicleId;
    private String route;
    private String status;
    private LocalDateTime updatedAt;
}
