package com.example.ucenje.ucenje.config;

import com.example.ucenje.ucenje.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
//OncePerRequest kaze da ce se kroz ovo proci samo jednom po requestu
@Component
public class JwtAuthFilter extends OncePerRequestFilter {


    private final JwtService jwtService;

    public JwtAuthFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }


    //Jedina metoda koju spring ima izvrsAVA SE ZA SVAKI HTTP zahtev,
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain chain)  throws ServletException, IOException {
        String header = request.getHeader("Authorization");

        if(header!= null && header.startsWith("Bearer ")){
            String token = header.substring(7);
            try{
                Claims claims = jwtService.parseToken(token);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                claims.getSubject(), null, List.of());

                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (JwtException e) {
                // nevažeći token: ne postavljamo ništa, Spring će vratiti 401/403
            }


        }
        chain.doFilter(request, response);
    }

    }
