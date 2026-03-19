
package com.mycompany.petadoptiongui;

import java.io.*;
import java.util.ArrayList;

public class PetManager {
    private ArrayList<Pet> pets = new ArrayList<>();
    private ArrayList<Adopter> adopters = new ArrayList<>();
    private int nextId = 1;

    public void addPet(String name, String type, int age, String health) {
        pets.add(new Pet(nextId++, name, type, age, health));
    }

    public ArrayList<Pet> getAvailablePets() {
        ArrayList<Pet> available = new ArrayList<>();
        for (Pet p : pets) {
            if (!p.isAdopted()) {
                available.add(p);
            }
        }
        return available;
    }

    public String adoptPet(int id, String name, String contact) {
        for (Pet p : pets) {
            if (p.getId() == id && !p.isAdopted()) {
                p.adopt();
                adopters.add(new Adopter(name, contact, p));
                return "Adoption Successful!";
            }
        }
        return "Pet not found or already adopted.";
    }

    // ✅ NEW: Update health
    public String updatePetHealth(int id, String newHealth) {
        for (Pet p : pets) {
            if (p.getId() == id) {
                p.setHealthStatus(newHealth);
                return "Health status updated!";
            }
        }
        return "Pet not found.";
    }

    public ArrayList<Adopter> getAdopters() {
        return adopters;
    }

    public void saveData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("pets.dat"));
            oos.writeObject(pets);
            oos.writeObject(adopters);
            oos.close();
        } catch (Exception e) {
            System.out.println("Save error");
        }
    }

    public void loadData() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("pets.dat"));
            pets = (ArrayList<Pet>) ois.readObject();
            adopters = (ArrayList<Adopter>) ois.readObject();

            for (Pet p : pets) {
                if (p.getId() >= nextId) {
                    nextId = p.getId() + 1;
                }
            }

            ois.close();
        } catch (Exception e) {
            System.out.println("No previous data");
        }
    }
}