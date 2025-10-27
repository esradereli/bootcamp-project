package com.example.bootcamp.service;

import com.example.bootcamp.dto.blacklist.*;
import java.util.List;

public interface BlacklistService {
    void add(CreateBlacklistRequest request);
    void update(UpdateBlacklistRequest request);
    void delete(int id);
    GetBlacklistResponse getById(int id);
    List<GetBlacklistResponse> getAll();
}
