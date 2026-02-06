package model;

import exception.InvalidInputException;

public class Pet {
    private int petId;
    private String name;
    private String species;
    private int age;
    private double weightKg;
    private int ownerId;

    public Pet(int petId, String name, String species, int age, double weightKg, int ownerId) {
        this.petId = petId;
        setName(name);
        setSpecies(species);
        setAge(age);
        setWeightKg(weightKg);
        setOwnerId(ownerId);
    }

    public int getPetId() { return petId; }
    public String getName() { return name; }
    public String getSpecies() { return species; }
    public int getAge() { return age; }
    public double getWeightKg() { return weightKg; }
    public int getOwnerId() { return ownerId; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new InvalidInputException("Pet name cannot be empty");
        this.name = name.trim();
    }

    public void setSpecies(String species) {
        if (species == null || species.trim().isEmpty()) throw new InvalidInputException("Species cannot be empty");
        this.species = species.trim();
    }

    public void setAge(int age) {
        if (age < 0) throw new InvalidInputException("Age cannot be negative");
        this.age = age;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg <= 0) throw new InvalidInputException("Weight must be > 0");
        this.weightKg = weightKg;
    }

    public void setOwnerId(int ownerId) {
        if (ownerId <= 0) throw new InvalidInputException("Owner ID must be > 0");
        this.ownerId = ownerId;
    }

    public boolean isSenior() {
        return age >= 10;
    }

    @Override
    public String toString() {
        return "Pet{id=" + petId + ", name='" + name + "', species='" + species + "', age=" + age +
                ", weightKg=" + weightKg + ", ownerId=" + ownerId + "}";
    }
}
