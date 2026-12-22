package com.example.ucenje.ucenje.repository;

import com.example.ucenje.ucenje.model.City;

import com.example.ucenje.ucenje.model.RealEstate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Integer> {
    public boolean existsById(int cityId);

}
