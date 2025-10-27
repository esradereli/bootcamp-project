package com.example.bootcamp.dto.bootcamp;

import com.example.bootcamp.entity.enums.BootcampState;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateBootcampRequest {
    private String name;
    private int instructorId;
    private LocalDate startDate;
    private LocalDate endDate;
    private BootcampState bootcampState;
}
