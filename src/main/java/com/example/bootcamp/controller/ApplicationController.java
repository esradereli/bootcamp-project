package com.example.bootcamp.controller;

import com.example.bootcamp.dto.application.*;
import com.example.bootcamp.service.ApplicationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")

public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public void add(@RequestBody CreateApplicationRequest request) {
        applicationService.add(request);
    }

    @PutMapping
    public void update(@RequestBody UpdateApplicationRequest request) {
        applicationService.update(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        applicationService.delete(id);
    }

    @GetMapping("/{id}")
    public GetApplicationResponse getById(@PathVariable int id) {
        return applicationService.getById(id);
    }

    @GetMapping
    public List<GetApplicationResponse> getAll() {
        return applicationService.getAll();
    }
}
