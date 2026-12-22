package com.example.ucenje.ucenje.exceptions;

//Konfliktna greska, tipa korisnik sa datim mailom vec postoji.
public class ConflictException extends RuntimeException{
    public ConflictException(String error){
        super(error);
    }
}
