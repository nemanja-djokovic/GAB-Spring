package com.example.ucenje.ucenje.exceptions;

public class NotFoundExceptions  extends RuntimeException{

    public NotFoundExceptions(){
        super("ne postoji");
    }
    public NotFoundExceptions(String ressource){
        super(ressource +  " sa " + "ne postoji");
    }
    public NotFoundExceptions(String ressource, int id){
        super(ressource +  " sa " + id + " ne postoji");
    }
}
