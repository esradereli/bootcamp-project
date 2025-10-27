package com.example.bootcamp.service.impl;

import com.example.bootcamp.dto.blacklist.*;
import com.example.bootcamp.entity.Blacklist;
import com.example.bootcamp.mapper.BlacklistMapper;
import com.example.bootcamp.repository.BlacklistRepository;
import com.example.bootcamp.service.BlacklistService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class BlacklistServiceImpl implements BlacklistService {

    private final BlacklistRepository blacklistRepository;
    private final BlacklistMapper blacklistMapper;

    public BlacklistServiceImpl(BlacklistRepository blacklistRepository, BlacklistMapper blacklistMapper) {
        this.blacklistRepository = blacklistRepository;
        this.blacklistMapper = blacklistMapper;
    }

    @Override
    public void add(CreateBlacklistRequest request) {
        Blacklist blacklist = blacklistMapper.toBlacklist(request);
        blacklistRepository.save(blacklist);
    }

    @Override
    public void update(UpdateBlacklistRequest request) {
        Blacklist updated = blacklistMapper.toBlacklist(request);
        blacklistRepository.save(updated);
    }

    @Override
    public void delete(int id) {
        blacklistRepository.deleteById(id);
    }

    @Override
    public GetBlacklistResponse getById(int id) {
        Blacklist blacklist = blacklistRepository.findById(id).orElseThrow();
        return blacklistMapper.toGetResponse(blacklist);
    }

    @Override
    public List<GetBlacklistResponse> getAll() {
        return blacklistMapper.toGetResponseList(blacklistRepository.findAll());
    }
}
