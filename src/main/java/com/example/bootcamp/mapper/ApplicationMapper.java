package com.example.bootcamp.mapper;

import com.example.bootcamp.dto.application.*;
import com.example.bootcamp.entity.Application;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    Application toApplication(CreateApplicationRequest request);
    Application toApplication(UpdateApplicationRequest request);

    GetApplicationResponse toGetResponse(Application application);
    List<GetApplicationResponse> toGetResponseList(List<Application> applications);
}
