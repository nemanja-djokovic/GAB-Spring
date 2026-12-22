package com.example.ucenje.ucenje.repository;

import com.example.ucenje.ucenje.model.RealEstate;
import com.example.ucenje.ucenje.model.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RealEstateRepository  extends JpaRepository<RealEstate, Integer> {
    public List<RealEstate> findAll();
    public Optional<RealEstate> findById(int id);
    public boolean existsById(int Id);
}
