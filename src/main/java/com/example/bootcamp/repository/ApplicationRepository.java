package com.example.bootcamp.repository;

import com.example.bootcamp.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
    List<Application> findByApplicantId(int applicantId); // custom method
}
