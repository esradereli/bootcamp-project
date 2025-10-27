package com.example.bootcamp.dto.blacklist;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateBlacklistRequest {
    private String reason;
    private LocalDate date;
    private int applicantId;
}
