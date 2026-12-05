package com.devopsproject2.controller;

import com.devopsproject2.dto.CurrentTimeResponse;
import com.devopsproject2.service.TimeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/time")
public class TimeController {

    private final TimeService timeService;

    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }

    @GetMapping
    public CurrentTimeResponse currentTime() {
        return new CurrentTimeResponse(timeService.currentTime());
    }
}
