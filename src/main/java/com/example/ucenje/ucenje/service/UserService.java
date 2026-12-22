package com.example.ucenje.ucenje.service;

import com.example.ucenje.ucenje.DTO.Auth.CompanyDTO;
import com.example.ucenje.ucenje.DTO.Auth.PrivateUserDTO;
import com.example.ucenje.ucenje.repository.UserBasicRepository;
import com.example.ucenje.ucenje.repository.UserRepository;
import com.example.ucenje.ucenje.DTO.Auth.RegisterRequest;
import com.example.ucenje.ucenje.model.Company;
import com.example.ucenje.ucenje.model.User;
import com.example.ucenje.ucenje.model.UserBasic;
import com.example.ucenje.ucenje.repository.CompanyRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserBasicRepository userBasicRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserBasicRepository userBasicRepository, CompanyRepository companyRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userBasicRepository = userBasicRepository;
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public Optional<User> loadUserByEmail(String email){
        return userRepository.findByEmail(email);
    }
    @Transactional
    public void register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = new User();
        user.setEmail(req.email());
        user.setPassword(passwordEncoder.encode(req.password()));
        user.setUserRole(1);
        user.setIsActive((short) 1);

        switch (req) {
            case PrivateUserDTO p -> {
                user.setUserType(1);
                userRepository.save(user);

                UserBasic basic = new UserBasic();
                basic.setFirstName(p.firstName());
                basic.setLastName(p.lastName());
                basic.setAddress(p.address());
                basic.setUser(user);
                userBasicRepository.save(basic);
            }
            case CompanyDTO l -> {
                user.setUserType(2);
                userRepository.save(user);

                Company company = new Company();
                company.setName(l.name());
                company.setBip(l.bip());
                company.setLocation(l.location());
                company.setUser(user);
                company.setLogo("");
                companyRepository.save(company);
            }
        }
    }
}
