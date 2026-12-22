package com.example.ucenje.ucenje.controller;

import com.example.ucenje.ucenje.DTO.HTTPResponse.ApiResponse;
import com.example.ucenje.ucenje.exceptions.NotFoundExceptions;
import com.example.ucenje.ucenje.repository.UserRepository;
import com.example.ucenje.ucenje.model.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class HomeController {
    private final UserRepository repo;

    public HomeController(UserRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public ResponseEntity<ApiResponse<List<User>>> hello(){
        return ResponseEntity.ok(ApiResponse.ok(repo.findAll()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> hello(@PathVariable int id){
        return ResponseEntity.ok(ApiResponse.ok(repo.findById(id).orElseThrow(() -> new NotFoundExceptions("Nismo nasli ni jedan rezultat"))));
    }

    @GetMapping("/email/{email}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<User>> nadjiPoEmail(@PathVariable String email){
        return ResponseEntity.ok(ApiResponse.ok(repo.mojMetod(email).orElseThrow(() -> new NotFoundExceptions("Nismo nasli ni jedan rezultat"))));

    }

    @GetMapping("/azuriraj/{id}")
    @PreAuthorize("isAuthenticated()")
    public void azurirajKorisnika(@PathVariable int id){
        User u = repo.findById(id).orElseThrow(()-> new RuntimeException("Korisnik nije pronadjen"));
        u.setEmail("TestEmaiL@test.com");
        repo.save(u);

    }

    @GetMapping("/test")
    @PreAuthorize("isAuthenticated()")
    public void test(){
        List<User> l = repo.findAll();
    }
}
