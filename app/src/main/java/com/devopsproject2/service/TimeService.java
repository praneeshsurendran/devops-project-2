package com.devopsproject2.service;

import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TimeService {

    public Instant currentTime() {
        return Instant.now();
    }
}
