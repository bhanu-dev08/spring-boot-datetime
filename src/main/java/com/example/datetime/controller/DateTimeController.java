package com.example.datetime.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DateTimeController {

    @GetMapping("/datetime")
    public Map<String, String> getCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        
        Map<String, String> response = new HashMap<>();
        response.put("dateTime", now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        response.put("date", now.toLocalDate().toString());
        response.put("time", now.toLocalTime().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        
        return response;
    }

    @GetMapping("/date")
    public Map<String, String> getCurrentDate() {
        Map<String, String> response = new HashMap<>();
        response.put("date", LocalDate.now().toString());
        return response;
    }

    @GetMapping("/time")
    public Map<String, String> getCurrentTime() {
        Map<String, String> response = new HashMap<>();
        response.put("time", LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        return response;
    }
}

