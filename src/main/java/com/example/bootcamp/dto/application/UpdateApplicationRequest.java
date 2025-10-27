package com.example.bootcamp.dto.application;

import com.example.bootcamp.entity.enums.ApplicationState;
import lombok.Data;

@Data
public class UpdateApplicationRequest {
    private int id;
    private int applicantId;
    private int bootcampId;
    private ApplicationState applicationState;
}
