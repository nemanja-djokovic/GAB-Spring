package com.example.ucenje.ucenje.DTO;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class RealEstateDTO {

    @NotBlank(message = "Naslov je obavezan")
    @Size(min = 3, max = 200, message = "Naslov mora imati između 3 i 200 znakova")
    public String title;

    @NotNull(message = "Grad je obavezan")
    public Integer city;                  // FK na city.id (int u bazi)

    @NotBlank(message = "Adresa je obavezna")
    public String adress;

    @NotNull
    public Short typeObject;              // FK na tip_objekta.id (smallint)

    public @NotNull(message = "Grad je obavezan") Integer getCity() {
        return city;
    }

    public void setCity(@NotNull(message = "Grad je obavezan") Integer city) {
        this.city = city;
    }

    public @NotBlank(message = "Naslov je obavezan") @Size(min = 3, max = 200, message = "Naslov mora imati između 3 i 200 znakova") String getTitle() {
        return title;
    }

    public void setTitle(@NotBlank(message = "Naslov je obavezan") @Size(min = 3, max = 200, message = "Naslov mora imati između 3 i 200 znakova") String title) {
        this.title = title;
    }

    public @NotBlank(message = "Adresa je obavezna") String getAdress() {
        return adress;
    }

    public void setAdress(@NotBlank(message = "Adresa je obavezna") String adress) {
        this.adress = adress;
    }

    public @NotNull Short getTypeObject() {
        return typeObject;
    }

    public void setTypeObject(@NotNull Short typeObject) {
        this.typeObject = typeObject;
    }

    public @NotNull @DecimalMin(value = "0.0", message = "Broj soba ne može biti negativan") Float getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(@NotNull @DecimalMin(value = "0.0", message = "Broj soba ne može biti negativan") Float numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public @NotNull Boolean getTerrace() {
        return terrace;
    }

    public void setTerrace(@NotNull Boolean terrace) {
        this.terrace = terrace;
    }

    public @NotNull @DecimalMin(value = "1.0", message = "Površina mora biti veća od 0") Float getArea() {
        return area;
    }

    public void setArea(@NotNull @DecimalMin(value = "1.0", message = "Površina mora biti veća od 0") Float area) {
        this.area = area;
    }

    public @NotNull @DecimalMin(value = "100", message = "Cijena ne može biti manja od 100") @DecimalMax(value = "99999999", message = "Cijena je previsoka") BigDecimal getPrice() {
        return price;
    }

    public void setPrice(@NotNull @DecimalMin(value = "100", message = "Cijena ne može biti manja od 100") @DecimalMax(value = "99999999", message = "Cijena je previsoka") BigDecimal price) {
        this.price = price;
    }

    public @NotBlank(message = "Opis je obavezan") String getDescription() {
        return description;
    }

    public void setDescription(@NotBlank(message = "Opis je obavezan") String description) {
        this.description = description;
    }

    public @NotNull Integer getOwner() {
        return owner;
    }

    public void setOwner(@NotNull Integer owner) {
        this.owner = owner;
    }

    public @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0") BigDecimal getLat() {
        return lat;
    }

    public void setLat(@DecimalMin(value = "-90.0") @DecimalMax(value = "90.0") BigDecimal lat) {
        this.lat = lat;
    }

    public @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0") BigDecimal getLng() {
        return lng;
    }

    public void setLng(@DecimalMin(value = "-180.0") @DecimalMax(value = "180.0") BigDecimal lng) {
        this.lng = lng;
    }

    public @NotNull Boolean getShowMap() {
        return showMap;
    }

    public void setShowMap(@NotNull Boolean showMap) {
        this.showMap = showMap;
    }

    @NotNull
    @DecimalMin(value = "0.0", message = "Broj soba ne može biti negativan")
    public Float numberOfRooms;           // real

    @NotNull
    public Boolean terrace;               // bit

    @NotNull
    @DecimalMin(value = "1.0", message = "Površina mora biti veća od 0")
    public Float area;                    // real

    @NotNull
    @DecimalMin(value = "100", message = "Cijena ne može biti manja od 100")
    @DecimalMax(value = "99999999", message = "Cijena je previsoka")
    public BigDecimal price;              // decimal(10,0)

    @NotBlank(message = "Opis je obavezan")
    public String description;

    @NotNull
    public Integer owner;                 // FK na user.id (int)

    @DecimalMin(value = "-90.0") @DecimalMax(value = "90.0")
    public BigDecimal lat;                // decimal(9,6), opciono

    @DecimalMin(value = "-180.0") @DecimalMax(value = "180.0")
    public BigDecimal lng;                // decimal(9,6), opciono

    @NotNull
    public Boolean showMap;


}
