package com.example.bootcamp.service.impl;

import com.example.bootcamp.dto.application.*;
import com.example.bootcamp.entity.Application;
import com.example.bootcamp.mapper.ApplicationMapper;
import com.example.bootcamp.repository.ApplicationRepository;
import com.example.bootcamp.service.ApplicationService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository, ApplicationMapper applicationMapper) {
        this.applicationRepository = applicationRepository;
        this.applicationMapper = applicationMapper;
    }

    @Override
    public void add(CreateApplicationRequest request) {
        Application application = applicationMapper.toApplication(request);
        applicationRepository.save(application);
    }

    @Override
    public void update(UpdateApplicationRequest request) {
        Application updated = applicationMapper.toApplication(request);
        applicationRepository.save(updated);
    }

    @Override
    public void delete(int id) {
        applicationRepository.deleteById(id);
    }

    @Override
    public GetApplicationResponse getById(int id) {
        Application application = applicationRepository.findById(id).orElseThrow();
        return applicationMapper.toGetResponse(application);
    }

    @Override
    public List<GetApplicationResponse> getAll() {
        return applicationMapper.toGetResponseList(applicationRepository.findAll());
    }
}
