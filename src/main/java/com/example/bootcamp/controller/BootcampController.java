package com.example.bootcamp.controller;

import com.example.bootcamp.dto.bootcamp.*;
import com.example.bootcamp.entity.Bootcamp;
import com.example.bootcamp.service.BootcampService;
import com.example.bootcamp.dto.GetBootcampResponse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bootcamps")

public class BootcampController {

    private final BootcampService bootcampService;

    public BootcampController(BootcampService bootcampService) {
        this.bootcampService = bootcampService;
    }



    @PostMapping
    public void add(@RequestBody CreateBootcampRequest request) {
        bootcampService.add(request);
    }

    @PutMapping
    public void update(@RequestBody UpdateBootcampRequest request) {
        bootcampService.update(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        bootcampService.delete(id);
    }

    @GetMapping("/{id}")
    public GetBootcampResponse getById(@PathVariable int id) {
        return bootcampService.getById(id);
    }

    @GetMapping
    public List<GetBootcampResponse> getAll() {
        return bootcampService.getAll();
    }
}

