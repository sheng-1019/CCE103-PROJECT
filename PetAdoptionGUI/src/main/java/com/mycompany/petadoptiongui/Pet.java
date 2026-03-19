
package com.mycompany.petadoptiongui;

import java.io.Serializable;

public class Pet implements Serializable {
    private int id;
    private String name;
    private String type;
    private int age;
    private String healthStatus;
    private boolean adopted;

    public Pet(int id, String name, String type, int age, String healthStatus) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.age = age;
        this.healthStatus = healthStatus;
        this.adopted = false;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getAge() { return age; }
    public String getHealthStatus() { return healthStatus; }
    public boolean isAdopted() { return adopted; }

    public void adopt() {
        this.adopted = true;
    }

    // ✅ NEW: Update health
    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nName: " + name +
               "\nType: " + type +
               "\nAge: " + age +
               "\nHealth: " + healthStatus +
               "\nStatus: " + (adopted ? "Adopted" : "Available") + "\n";
    }
}