package com.vethospital.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Vaccination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String animalName;
    private String vaccineName;
    private LocalDate vaccinationDate;
    private LocalDate nextDueDate;
    private String doctorName;
    public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getAnimalName() {
    return animalName;
}

public void setAnimalName(String animalName) {
    this.animalName = animalName;
}

public String getVaccineName() {
    return vaccineName;
}

public void setVaccineName(String vaccineName) {
    this.vaccineName = vaccineName;
}

public LocalDate getVaccinationDate() {
    return vaccinationDate;
}

public void setVaccinationDate(LocalDate vaccinationDate) {
    this.vaccinationDate = vaccinationDate;
}

public LocalDate getNextDueDate() {
    return nextDueDate;
}

public void setNextDueDate(LocalDate nextDueDate) {
    this.nextDueDate = nextDueDate;
}

public String getDoctorName() {
    return doctorName;
}

public void setDoctorName(String doctorName) {
    this.doctorName = doctorName;
}
}