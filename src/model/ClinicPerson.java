package model;

import exception.InvalidInputException;

public abstract class ClinicPerson {
    protected int id;
    protected String fullName;

    public ClinicPerson(int id, String fullName) {
        this.id = id; // 0 допустим для INSERT (SERIAL)
        setFullName(fullName);
    }

    public abstract String getRole();   // abstract method
    public abstract void introduce();   // polymorphism demo

    public int getId() { return id; }
    public String getFullName() { return fullName; }

    // setters must throw exceptions :contentReference[oaicite:15]{index=15}
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new InvalidInputException("Full name cannot be empty");
        }
        this.fullName = fullName.trim();
    }
}
