package com.vethospital.backend.repository;

import com.vethospital.backend.entity.Vaccination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VaccinationRepository
        extends JpaRepository<Vaccination, Long> {

}