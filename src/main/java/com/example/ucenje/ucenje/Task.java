package com.example.ucenje.ucenje;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/* Preko jakarte pristupamo anotacijama za notnul duzinu i slicno
a implementaciju vrsi Hibernate validator.
Postoji i hibernate ORM koji mapira DTO na bazu
Ceste validacije su NotNull NotBlank, NotEmpty, Size, Min, Max, Email, Pattern(regexp=*)

 */


public class Task{
    @NotNull(message = "id can't be null")
    private int id;
    @Size( min = 3, max = 25, message = "Size can't be smaller than 3 and larger than 25")
    private String name;
    public void setId(int id){
        this.id=id;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
}
