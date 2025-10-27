package com.example.bootcamp.service;

import com.example.bootcamp.dto.bootcamp.*;
import java.util.List;
import com.example.bootcamp.dto.GetBootcampResponse;

public interface BootcampService {
    void add(CreateBootcampRequest request);
    void update(UpdateBootcampRequest request);
    void delete(int id);
    GetBootcampResponse getById(int id);
    List<GetBootcampResponse> getAll();
}
