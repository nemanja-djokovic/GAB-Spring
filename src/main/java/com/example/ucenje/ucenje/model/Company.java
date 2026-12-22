package com.example.ucenje.ucenje.model;

import jakarta.persistence.*;

@Entity
@Table(name = "company", schema = "phpapp")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "BIP", nullable = false)
    private String bip;

    @Column(name = "location")
    private String location;

    @Column(name = "logo")
    private String logo;   // tip zavisi od kolone, vidi dole

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fk_id", nullable = false, unique = true)
    private User user;

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getBip() {
        return bip;
    }

    public void setBip(String bip) {
        this.bip = bip;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}