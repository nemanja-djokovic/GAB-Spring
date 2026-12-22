package com.example.ucenje.ucenje.service;

import com.example.ucenje.ucenje.DTO.RealEstateDTO;
import com.example.ucenje.ucenje.exceptions.NotFoundExceptions;
import com.example.ucenje.ucenje.model.City;
import com.example.ucenje.ucenje.model.RealEstate;
import com.example.ucenje.ucenje.repository.RealEstateRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RealEstateServices {
    private final RealEstateRepository repo;
    private final CityService city;
    public RealEstateServices(RealEstateRepository repo, CityService city){
        this.repo = repo;
        this.city=city;
    }

    public List<RealEstate> getAll(){
        return repo.findAll();
    }
    public RealEstate getById(int Id){
        return repo.findById(Id).orElseThrow(() -> new NotFoundExceptions("Nismo pronasli rezultat"));
    }
    @Transactional
    public Long addRealEstate(RealEstateDTO dto){
        if(!city.cityExists(dto.city)) throw new RuntimeException();

        City grad = city.getCityOrThrow(dto.city);
        RealEstate re = new RealEstate();
        re.setTitle(dto.title);
        re.setCityRel(grad);
        re.setAdress(dto.adress);
        re.setTypeObject(dto.typeObject);
        re.setNumberOfRooms(dto.numberOfRooms);
        re.setTerrace(dto.terrace);
        re.setArea(dto.area);
        re.setPrice(dto.price);
        re.setDescription(dto.description);
        re.setOwner(dto.owner);
        re.setLat(dto.lat);
        re.setLng(dto.lng);
        re.setRegistered(false);
        re.setIsActive(1);
        re.setStatus(0);
        re.setShowMap(dto.showMap);
        RealEstate id = repo.save(re);
        return id.getId();
    }

    @Transactional
    public boolean deleteRealEstate(int id){
        if(!repo.existsById(id)){
            throw new RuntimeException("Doslo je do greske");
        }
        repo.deleteById(id);
        return true;
    }

    @Transactional
    public boolean updateRealEstate(int id, RealEstateDTO dto){
        RealEstate realestate = repo.findById(id).orElseThrow(() ->  new RuntimeException("No realestate by that ID"));
        City c = city.getCityOrThrow(dto.city);
        realestate.setTitle(dto.title);
        realestate.setCityRel(c);
        realestate.setAdress(dto.adress);
        realestate.setTypeObject(dto.typeObject);
        realestate.setNumberOfRooms(dto.numberOfRooms);
        realestate.setTerrace(dto.terrace);
        realestate.setArea(dto.area);
        realestate.setPrice(dto.price);
        realestate.setDescription(dto.description);
        realestate.setOwner(dto.owner);
        realestate.setLat(dto.lat);
        realestate.setLng(dto.lng);
        realestate.setRegistered(false);
        realestate.setIsActive(1);
        realestate.setStatus(0);
        realestate.setShowMap(dto.showMap);
        repo.save(realestate);
        return true;
    }
}
