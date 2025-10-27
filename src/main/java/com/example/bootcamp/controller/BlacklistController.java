package com.example.bootcamp.controller;

import com.example.bootcamp.dto.blacklist.*;
import com.example.bootcamp.service.BlacklistService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blacklists")

public class BlacklistController {

    private final BlacklistService blacklistService;

    public BlacklistController(BlacklistService blacklistService) {
        this.blacklistService = blacklistService;
    }

    @PostMapping
    public void add(@RequestBody CreateBlacklistRequest request) {
        blacklistService.add(request);
    }

    @PutMapping
    public void update(@RequestBody UpdateBlacklistRequest request) {
        blacklistService.update(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        blacklistService.delete(id);
    }

    @GetMapping("/{id}")
    public GetBlacklistResponse getById(@PathVariable int id) {
        return blacklistService.getById(id);
    }

    @GetMapping
    public List<GetBlacklistResponse> getAll() {
        return blacklistService.getAll();
    }
}
