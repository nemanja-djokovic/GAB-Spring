package com.example.ucenje.ucenje.model;

import jakarta.persistence.*;

@Entity
@Table(name="city", schema="phpapp")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCityName() {
        return CityName;
    }

    public void setCityName(String cityName) {
        CityName = cityName;
    }

    public String getZip() {
        return Zip;
    }

    public void setZip(String zip) {
        Zip = zip;
    }

    @Column(name="city")
    private String CityName;

    @Column(name="zip")
    private String Zip;

}
