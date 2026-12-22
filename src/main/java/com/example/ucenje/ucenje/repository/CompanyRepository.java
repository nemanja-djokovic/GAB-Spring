package com.example.ucenje.ucenje.repository;


import com.example.ucenje.ucenje.model.Company;
import com.example.ucenje.ucenje.model.RealEstate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository   extends JpaRepository<Company, Integer> {
}
