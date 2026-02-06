package model;

import exception.InvalidInputException;
import interfaces.Payable;

public class Veterinarian extends ClinicPerson implements Payable {
    private String specialization;
    private double salary;
    private int experienceYears;

    public Veterinarian(int vetId, String fullName, String specialization, double salary, int experienceYears) {
        super(vetId, fullName);
        setSpecialization(specialization);
        setSalary(salary);
        setExperienceYears(experienceYears);
    }

    @Override
    public String getRole() {
        return "VETERINARIAN";
    }

    @Override
    public void introduce() {
        System.out.println("Vet: " + fullName + " (" + specialization + "), exp=" + experienceYears);
    }

    public String getSpecialization() { return specialization; }
    public double getSalary() { return salary; }
    public int getExperienceYears() { return experienceYears; }

    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidInputException("Specialization cannot be empty");
        }
        this.specialization = specialization.trim();
    }

    public void setSalary(double salary) {
        if (salary < 0) throw new InvalidInputException("Salary cannot be negative");
        this.salary = salary;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) throw new InvalidInputException("Experience years cannot be negative");
        this.experienceYears = experienceYears;
    }

    @Override
    public double calculateMonthlyBonus() {
        // простая логика: 3% от зарплаты + 1000 если опыт >= 5
        return salary * 0.03 + (experienceYears >= 5 ? 1000 : 0);
    }

    @Override
    public String toString() {
        return "Veterinarian{id=" + id + ", fullName='" + fullName + "', specialization='" + specialization +
                "', salary=" + salary + ", experienceYears=" + experienceYears + "}";
    }
}
