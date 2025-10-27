package com.example.bootcamp.repository;

import com.example.bootcamp.entity.Blacklist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BlacklistRepository extends JpaRepository<Blacklist, Integer> {
    List<Blacklist> findByApplicantId(int applicantId); // custom method
}
