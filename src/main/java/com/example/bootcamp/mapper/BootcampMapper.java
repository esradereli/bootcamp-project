package com.example.bootcamp.mapper;

import com.example.bootcamp.dto.bootcamp.*;
import com.example.bootcamp.entity.Bootcamp;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BootcampMapper {

    Bootcamp toBootcamp(CreateBootcampRequest request);
    Bootcamp toBootcamp(UpdateBootcampRequest request);

    GetBootcampResponse toGetResponse(Bootcamp bootcamp);
    List<GetBootcampResponse> toGetResponseList(List<Bootcamp> bootcamps);
}

