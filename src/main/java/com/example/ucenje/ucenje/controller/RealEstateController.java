package com.example.ucenje.ucenje.controller;

import com.example.ucenje.ucenje.DTO.HTTPResponse.ApiResponse;
import com.example.ucenje.ucenje.DTO.RealEstateDTO;
import com.example.ucenje.ucenje.model.RealEstate;
import com.example.ucenje.ucenje.service.RealEstateServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
public class RealEstateController {

    private RealEstateServices service;
    public RealEstateController(RealEstateServices serv)
    {
        this.service = serv;
    }

    @GetMapping("realestate")
    public ResponseEntity<ApiResponse<List<RealEstate>>> getAll(){
        return ResponseEntity.ok(ApiResponse.ok(service.getAll())); //??
    }

    @GetMapping("realestate/{id}")
    public ResponseEntity<ApiResponse<RealEstate>> getOne(@PathVariable int id){
        return ResponseEntity.ok(ApiResponse.ok(service.getById(id)));
    }

    @PostMapping("realestate")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Long>> addOne(@Valid @RequestBody RealEstateDTO req){
        Long id = service.addRealEstate(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(id));
    }
    @DeleteMapping("realestate/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> deleteRealestate(@PathVariable int id){
        service.deleteRealEstate(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("realestate/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> putRealestate( @Valid @RequestBody RealEstateDTO dto, @PathVariable int id){
        service.updateRealEstate(id, dto);
        return ResponseEntity.noContent().build();
    }
}
