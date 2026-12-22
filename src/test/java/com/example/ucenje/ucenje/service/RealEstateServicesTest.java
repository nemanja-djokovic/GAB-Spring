package com.example.ucenje.ucenje.service;

import com.example.ucenje.ucenje.model.RealEstate;
import com.example.ucenje.ucenje.repository.RealEstateRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RealEstateServicesTest {

    @Mock
    RealEstateRepository repo;

    @Mock CityService cityService;

    @InjectMocks RealEstateServices services;


    @ParameterizedTest
    @ValueSource(ints = {0, 43, 10000})
    void getById_WhenNotFound_ThrowError(int id){

        when(repo.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, ()-> services.getById(id));

    }
}
