package com.example.bootcamp.repository;

import com.example.bootcamp.entity.Bootcamp;
import com.example.bootcamp.entity.enums.BootcampState;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BootcampRepository extends JpaRepository<Bootcamp, Integer> {
    List<Bootcamp> findByBootcampState(BootcampState state);
}
