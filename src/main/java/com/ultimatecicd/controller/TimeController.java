package com.ultimatecicd.controller;

import com.ultimatecicd.dto.CurrentTimeResponse;
import com.ultimatecicd.service.TimeService;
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
