package com.osanzana.msscheduleconsumer.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class JsonFileService {

    @Value("${app.schedule.path}")
    private String schedulePath;

    private Path basePath;
    private final ObjectMapper objectMapper;

    public JsonFileService() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @PostConstruct
    public void init() {
        basePath = Paths.get(schedulePath);
        try {
            Files.createDirectories(basePath);
        } catch (IOException e) {
            throw new RuntimeException("No se pudo crear directorio base", e);
        }
    }

    public void saveSchedule(Object data) {
        try {
            Files.createDirectories(basePath);

            String fileName = "schedule_" + System.currentTimeMillis() + ".json";
            File file = basePath.resolve(fileName).toFile();

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
        } catch (IOException e) {
            throw new RuntimeException("Error guardando archivo JSON", e);
        }
    }
}
