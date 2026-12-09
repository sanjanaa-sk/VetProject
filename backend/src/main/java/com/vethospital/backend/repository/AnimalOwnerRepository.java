package com.vethospital.backend.repository;

import com.vethospital.backend.entity.AnimalOwner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AnimalOwnerRepository extends JpaRepository<AnimalOwner, Long> {

    Optional<AnimalOwner> findByEmail(String email);

}