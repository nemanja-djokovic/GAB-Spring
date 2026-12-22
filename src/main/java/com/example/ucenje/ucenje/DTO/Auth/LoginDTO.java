package com.example.ucenje.ucenje.DTO.Auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDTO {
    @NotBlank(message = "Email je obavezan")
    @Size(min = 3, max = 200, message = "Email mora imati između 3 i 200 znakova")
    public String email;

    @NotBlank(message = "Lozinka je obavezan")
    @Size(min = 3, max = 200, message = "Lozinka mora imati između 3 i 200 znakova")
    public  String password;

    public @NotBlank(message = "Email je obavezan") @Size(min = 3, max = 200, message = "Email mora imati između 3 i 200 znakova") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email je obavezan") @Size(min = 3, max = 200, message = "Email mora imati između 3 i 200 znakova") String email) {
        this.email = email;
    }

    public @NotBlank(message = "Lozinka je obavezan") @Size(min = 3, max = 200, message = "Lozinka mora imati između 3 i 200 znakova") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "Lozinka je obavezan") @Size(min = 3, max = 200, message = "Lozinka mora imati između 3 i 200 znakova") String password) {
        this.password = password;
    }
}
