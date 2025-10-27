package com.example.bootcamp.service;

import com.example.bootcamp.dto.application.*;
import java.util.List;

public interface ApplicationService {
    void add(CreateApplicationRequest request);
    void update(UpdateApplicationRequest request);
    void delete(int id);
    GetApplicationResponse getById(int id);
    List<GetApplicationResponse> getAll();
}
