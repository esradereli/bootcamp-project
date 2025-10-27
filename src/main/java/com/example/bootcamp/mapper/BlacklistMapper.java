package com.example.bootcamp.mapper;

import com.example.bootcamp.dto.blacklist.*;
import com.example.bootcamp.entity.Blacklist;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BlacklistMapper {

    Blacklist toBlacklist(CreateBlacklistRequest request);
    Blacklist toBlacklist(UpdateBlacklistRequest request);

    GetBlacklistResponse toGetResponse(Blacklist blacklist);
    List<GetBlacklistResponse> toGetResponseList(List<Blacklist> blacklists);
}
