package com.example.bootcamp.entity;

import com.example.bootcamp.entity.enums.ApplicationState;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int applicantId;
    private int bootcampId;

    @Enumerated(EnumType.STRING)
    private ApplicationState applicationState;
}
