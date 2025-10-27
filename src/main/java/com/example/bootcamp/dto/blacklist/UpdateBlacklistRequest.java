package com.example.bootcamp.dto.blacklist;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateBlacklistRequest {
    private int id;
    private String reason;
    private LocalDate date;
    private int applicantId;
}
