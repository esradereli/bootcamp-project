package com.example.bootcamp.dto;
import com.example.bootcamp.dto.GetBootcampResponse;


public class GetBootcampResponse {
    private int id;
    private String name;

    // Getter ve Setter'lar
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

