package com.example.ucenje.ucenje.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "realestate", schema = "phpapp")
public class RealEstate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @ManyToOne
    @JoinColumn(name = "city", nullable = false)
    private City cityRel;

    @Column(name = "adress", nullable = false)
    private String adress;

    @Column(name = "typeObject", nullable = false)
    private Short typeObject;

    @Column(name = "numberOfRooms", nullable = false)
    private Float numberOfRooms;

    @Column(name = "terrace", nullable = false)
    private Boolean terrace;

    @Column(name = "area", nullable = false)
    private Float area;

    @Column(name = "price", nullable = false, precision = 10, scale = 0)
    private BigDecimal price;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "is_active", nullable = false)
    private Integer isActive;

    @Column(name = "owner", nullable = false)
    private Integer owner;

    @Column(name = "Lat", precision = 9, scale = 6)
    private BigDecimal lat;

    @Column(name = "Lng", precision = 9, scale = 6)
    private BigDecimal lng;

    @Column(name = "registered", nullable = false)
    private Boolean registered;

    @Column(name = "status")
    private Integer status;

    @Column(name = "created_at", nullable = false, insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "sold_at")
    private LocalDateTime soldAt;

    @Column(name = "show_map", nullable = false)
    private Boolean showMap;

    // ===== Getteri i setteri =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public City getCityRel() { return cityRel; }
    public void setCityRel(City cityRel) { this.cityRel = cityRel; }

    public String getAdress() { return adress; }
    public void setAdress(String adress) { this.adress = adress; }

    public Short getTypeObject() { return typeObject; }
    public void setTypeObject(Short typeObject) { this.typeObject = typeObject; }

    public Float getNumberOfRooms() { return numberOfRooms; }
    public void setNumberOfRooms(Float numberOfRooms) { this.numberOfRooms = numberOfRooms; }

    public Boolean getTerrace() { return terrace; }
    public void setTerrace(Boolean terrace) { this.terrace = terrace; }

    public Float getArea() { return area; }
    public void setArea(Float area) { this.area = area; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getIsActive() { return isActive; }
    public void setIsActive(Integer isActive) { this.isActive = isActive; }

    public Integer getOwner() { return owner; }
    public void setOwner(Integer owner) { this.owner = owner; }

    public BigDecimal getLat() { return lat; }
    public void setLat(BigDecimal lat) { this.lat = lat; }

    public BigDecimal getLng() { return lng; }
    public void setLng(BigDecimal lng) { this.lng = lng; }

    public Boolean getRegistered() { return registered; }
    public void setRegistered(Boolean registered) { this.registered = registered; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getSoldAt() { return soldAt; }
    public void setSoldAt(LocalDateTime soldAt) { this.soldAt = soldAt; }

    public Boolean getShowMap() { return showMap; }
    public void setShowMap(Boolean showMap) { this.showMap = showMap; }
}