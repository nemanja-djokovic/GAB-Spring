package com.example.ucenje.ucenje.repository;

import com.example.ucenje.ucenje.model.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

//Ovde nqasledjujemo JPA Repo i u njemu definisemo koji entitet koristimo i tip rpimarnog kljuca koji koristi
public interface UserRepository extends JpaRepository<User, Integer> {
    public Optional<User> findByEmail(String email);

    public Optional<User> findById(int Id);
     //Query se koristi za pisanje custom upita u JPQL u.
    @Query("SELECT u FROM User u WHERE u.email LIKE %:email%")
    public Optional<User> mojMetod(@Param("email") String email);

    //Izmeni email puter upita.

    @Modifying //  samo ako imamo @Query, za obicne save, delete i sl  ne treba, po defaultu @Query se smatra da je upit za citanje, ako pisemo upit koji menja sadrzaj onda moramo staviit @Modifying
    @Transactional // Definisemo da je sve unutar ove metode jedna transakcija, ili ce sve uspeti ili sve ponisti, @Modifying mora uvek da bude u okviru @transactional, sa tim da transactional moze da se nadje u okviru service metode takodje
    @Query("UPDATE User u SET u.email = :email WHERE u.id = :id")
    public void azurirajEmail(@Param("id") int id, @Param("email") String email);

    Optional<User> findFirstByEmail(String email);

    public boolean existsByEmail(String email);


}
