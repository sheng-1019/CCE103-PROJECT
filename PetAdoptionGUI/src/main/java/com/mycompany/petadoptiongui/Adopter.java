
package com.mycompany.petadoptiongui;

import java.io.Serializable;
import java.time.LocalDate;

public class Adopter implements Serializable {
    private final String name;
    private final String contact;
    private final Pet adoptedPet;
    private final String adoptionDate;

    public Adopter(String name, String contact, Pet adoptedPet) {
        this.name = name;
        this.contact = contact;
        this.adoptedPet = adoptedPet;
        this.adoptionDate = LocalDate.now().toString(); // ✅ auto date
    }

    @Override
    public String toString() {
        return "=== ADOPTER INFORMATION ===\n" +
               "Name: " + name +
               "\nContact: " + contact +
               "\nAdoption Date: " + adoptionDate +
               "\n\n=== PET HEALTH REPORT ===\n" +
               "Pet Name: " + adoptedPet.getName() +
               "\nType: " + adoptedPet.getType() +
               "\nAge: " + adoptedPet.getAge() +
               "\nInitial Health Check: " + adoptedPet.getHealthStatus() +
               "\nStatus: Adopted\n";
    }
}