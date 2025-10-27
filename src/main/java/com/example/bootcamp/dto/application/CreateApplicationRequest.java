package com.example.bootcamp.dto.application;

import com.example.bootcamp.entity.enums.ApplicationState;
import lombok.Data;

@Data
public class CreateApplicationRequest {
    private int applicantId;
    private int bootcampId;
    private ApplicationState applicationState;
}
