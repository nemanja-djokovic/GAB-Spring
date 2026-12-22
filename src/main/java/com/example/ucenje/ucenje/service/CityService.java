package com.example.ucenje.ucenje.service;

import com.example.ucenje.ucenje.model.City;
import com.example.ucenje.ucenje.repository.CityRepository;
import org.springframework.stereotype.Service;

@Service
public class CityService {

    private CityRepository repo;
    public CityService(CityRepository repo){
        this.repo = repo;
    }


    public boolean cityExists(int id){
        return repo.existsById(id);
    }
    public City getCityOrThrow(int id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("City is not found"));

    }

}
