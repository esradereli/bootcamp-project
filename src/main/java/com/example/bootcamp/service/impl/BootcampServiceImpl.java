package com.example.bootcamp.service.impl;

import com.example.bootcamp.dto.bootcamp.*;
import com.example.bootcamp.entity.Bootcamp;
import com.example.bootcamp.mapper.BootcampMapper;
import com.example.bootcamp.dto.GetBootcampResponse;

import com.example.bootcamp.repository.BootcampRepository;
import com.example.bootcamp.service.BootcampService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BootcampServiceImpl implements BootcampService {

    private final BootcampRepository bootcampRepository;
    private final BootcampMapper bootcampMapper;

    public BootcampServiceImpl(BootcampRepository bootcampRepository, BootcampMapper bootcampMapper) {
        this.bootcampRepository = bootcampRepository;
        this.bootcampMapper = bootcampMapper;
    }

    @Override
    public void add(CreateBootcampRequest request) {
        Bootcamp bootcamp = bootcampMapper.toBootcamp(request);
        bootcampRepository.save(bootcamp);
    }
    @Override
    public List<GetBootcampResponse> getAll() {
        List<Bootcamp> bootcamps = bootcampRepository.findAll();
        return bootcampMapper.toGetResponseList(bootcamps);
    }


    @Override
    public void update(UpdateBootcampRequest request) {
        Bootcamp updated = bootcampMapper.toBootcamp(request);
        bootcampRepository.save(updated);
    }

    @Override
    public void delete(int id) {
        bootcampRepository.deleteById(id);
    }

    @Override
    public GetBootcampResponse getById(int id) {
        Bootcamp bootcamp = bootcampRepository.findById(id).orElseThrow();
        return bootcampMapper.toGetResponse(bootcamp);
    }
}
