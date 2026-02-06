package menu;

import database.OwnerDAO;
import database.PetDAO;
import database.VeterinarianDAO;
import model.ClinicPerson;
import model.Owner;
import model.Pet;
import model.Veterinarian;

import java.util.List;
import java.util.Scanner;

public class VetClinicMenu implements Menu {
    private final Scanner scanner = new Scanner(System.in);

    // NO ArrayList storage in menu (Week 8) :contentReference[oaicite:27]{index=27}
    private final OwnerDAO ownerDAO = new OwnerDAO();
    private final PetDAO petDAO = new PetDAO();
    private final VeterinarianDAO vetDAO = new VeterinarianDAO();

    @Override
    public void displayMenu() {
        System.out.println("\n===============================");
        System.out.println("     VET CLINIC (DB SYSTEM)");
        System.out.println("===============================");
        System.out.println("1.  Add Owner");
        System.out.println("2.  Add Pet");
        System.out.println("3.  Add Veterinarian");

        System.out.println("4.  View All Owners");
        System.out.println("5.  View All Pets");
        System.out.println("6.  View All Veterinarians");

        System.out.println("7.  Update Owner");
        System.out.println("8.  Update Pet");
        System.out.println("9.  Update Veterinarian");

        System.out.println("10. Delete Owner (confirmation)");
        System.out.println("11. Delete Pet (confirmation)");
        System.out.println("12. Delete Veterinarian (confirmation)");

        System.out.println("13. Search Pets by Name (ILIKE)");
        System.out.println("14. Search Pets by Max Age (numeric)");
        System.out.println("15. Search Vets by Salary Range (BETWEEN)");
        System.out.println("16. Search Vets by Min Salary (>=)");

        System.out.println("17. Polymorphism Demo (introduce)");
        System.out.println("0.  Exit");
        System.out.print("Choose: ");
    }

    @Override
    public void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1 -> addOwner();
                    case 2 -> addPet();
                    case 3 -> addVeterinarian();
                    case 4 -> viewAllOwners();
                    case 5 -> viewAllPets();
                    case 6 -> viewAllVets();
                    case 7 -> updateOwner();
                    case 8 -> updatePet();
                    case 9 -> updateVet();
                    case 10 -> deleteOwnerSafe();
                    case 11 -> deletePetSafe();
                    case 12 -> deleteVetSafe();
                    case 13 -> searchPetsByName();
                    case 14 -> searchPetsByMaxAge();
                    case 15 -> searchVetsBySalaryRange();
                    case 16 -> searchVetsByMinSalary();
                    case 17 -> polymorphismDemo();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) { // required :contentReference[oaicite:28]{index=28}
                System.out.println("Input must be a number.");
            } catch (IllegalArgumentException e) { // our setters throw this :contentReference[oaicite:29]{index=29}
                System.out.println("Error: " + e.getMessage());
            }

            if (running) {
                System.out.print("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        scanner.close();
        System.out.println("Goodbye!");
    }

    // ---------- CREATE ----------
    private void addOwner() {
        System.out.println("\n--- ADD OWNER ---");
        System.out.print("Full name: ");
        String name = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Address: ");
        String address = scanner.nextLine();

        Owner owner = new Owner(0, name, phone, address);
        boolean ok = ownerDAO.insertOwner(owner);
        System.out.println(ok ? "Owner inserted." : "Insert failed.");
    }

    private void addPet() {
        System.out.println("\n--- ADD PET ---");
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Species: ");
        String species = scanner.nextLine();
        System.out.print("Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Weight (kg): ");
        double weight = Double.parseDouble(scanner.nextLine());
        System.out.print("Owner ID (must exist): ");
        int ownerId = Integer.parseInt(scanner.nextLine());

        // optional check: ensure owner exists
        if (ownerDAO.getOwnerById(ownerId) == null) {
            System.out.println("Owner not found. Create owner first.");
            return;
        }

        Pet pet = new Pet(0, name, species, age, weight, ownerId);
        boolean ok = petDAO.insertPet(pet);
        System.out.println(ok ? "Pet inserted." : "Insert failed.");
    }

    private void addVeterinarian() {
        System.out.println("\n--- ADD VETERINARIAN ---");
        System.out.print("Full name: ");
        String name = scanner.nextLine();
        System.out.print("Specialization: ");
        String spec = scanner.nextLine();
        System.out.print("Salary: ");
        double salary = Double.parseDouble(scanner.nextLine());
        System.out.print("Experience years: ");
        int exp = Integer.parseInt(scanner.nextLine());

        Veterinarian vet = new Veterinarian(0, name, spec, salary, exp);
        boolean ok = vetDAO.insertVeterinarian(vet);
        System.out.println(ok ? "Veterinarian inserted." : "Insert failed.");
    }

    // ---------- READ ----------
    private void viewAllOwners() {
        System.out.println("\n--- ALL OWNERS (FROM DB) ---");
        List<Owner> owners = ownerDAO.getAllOwners();
        if (owners.isEmpty()) System.out.println("No owners.");
        for (Owner o : owners) System.out.println(o);
    }

    private void viewAllPets() {
        System.out.println("\n--- ALL PETS (FROM DB) ---");
        List<Pet> pets = petDAO.getAllPets();
        if (pets.isEmpty()) System.out.println("No pets.");
        for (Pet p : pets) System.out.println(p);
    }

    private void viewAllVets() {
        System.out.println("\n--- ALL VETERINARIANS (FROM DB) ---");
        List<Veterinarian> vets = vetDAO.getAllVeterinarians();
        if (vets.isEmpty()) System.out.println("No vets.");
        for (Veterinarian v : vets) {
            System.out.println(v + " | bonus=" + v.calculateMonthlyBonus());
        }
    }

    // ---------- UPDATE (show current values first is recommended) :contentReference[oaicite:30]{index=30}
    private void updateOwner() {
        System.out.print("Owner ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Owner old = ownerDAO.getOwnerById(id);
        if (old == null) {
            System.out.println("Owner not found.");
            return;
        }
        System.out.println("Current: " + old);

        System.out.print("New name [" + old.getFullName() + "]: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) name = old.getFullName();

        System.out.print("New phone [" + old.getPhone() + "]: ");
        String phone = scanner.nextLine();
        if (phone.trim().isEmpty()) phone = old.getPhone();

        System.out.print("New address [" + old.getAddress() + "]: ");
        String addr = scanner.nextLine();
        if (addr.trim().isEmpty()) addr = old.getAddress();

        Owner updated = new Owner(id, name, phone, addr);
        boolean ok = ownerDAO.updateOwner(updated);
        System.out.println(ok ? "Owner updated." : "Update failed.");
    }

    private void updatePet() {
        System.out.print("Pet ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Pet old = petDAO.getPetById(id);
        if (old == null) {
            System.out.println("Pet not found.");
            return;
        }
        System.out.println("Current: " + old);

        System.out.print("New name [" + old.getName() + "]: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) name = old.getName();

        System.out.print("New species [" + old.getSpecies() + "]: ");
        String species = scanner.nextLine();
        if (species.trim().isEmpty()) species = old.getSpecies();

        System.out.print("New age [" + old.getAge() + "]: ");
        String ageIn = scanner.nextLine();
        int age = ageIn.trim().isEmpty() ? old.getAge() : Integer.parseInt(ageIn);

        System.out.print("New weight [" + old.getWeightKg() + "]: ");
        String wIn = scanner.nextLine();
        double w = wIn.trim().isEmpty() ? old.getWeightKg() : Double.parseDouble(wIn);

        System.out.print("New ownerId [" + old.getOwnerId() + "]: ");
        String oIn = scanner.nextLine();
        int ownerId = oIn.trim().isEmpty() ? old.getOwnerId() : Integer.parseInt(oIn);

        if (ownerDAO.getOwnerById(ownerId) == null) {
            System.out.println("Owner not found. Update cancelled.");
            return;
        }

        Pet updated = new Pet(id, name, species, age, w, ownerId);
        boolean ok = petDAO.updatePet(updated);
        System.out.println(ok ? "Pet updated." : "Update failed.");
    }

    private void updateVet() {
        System.out.print("Vet ID to update: ");
        int id = Integer.parseInt(scanner.nextLine());

        Veterinarian old = vetDAO.getVeterinarianById(id);
        if (old == null) {
            System.out.println("Vet not found.");
            return;
        }
        System.out.println("Current: " + old);

        System.out.print("New name [" + old.getFullName() + "]: ");
        String name = scanner.nextLine();
        if (name.trim().isEmpty()) name = old.getFullName();

        System.out.print("New specialization [" + old.getSpecialization() + "]: ");
        String spec = scanner.nextLine();
        if (spec.trim().isEmpty()) spec = old.getSpecialization();

        System.out.print("New salary [" + old.getSalary() + "]: ");
        String sIn = scanner.nextLine();
        double salary = sIn.trim().isEmpty() ? old.getSalary() : Double.parseDouble(sIn);

        System.out.print("New experience [" + old.getExperienceYears() + "]: ");
        String eIn = scanner.nextLine();
        int exp = eIn.trim().isEmpty() ? old.getExperienceYears() : Integer.parseInt(eIn);

        Veterinarian updated = new Veterinarian(id, name, spec, salary, exp);
        boolean ok = vetDAO.updateVeterinarian(updated);
        System.out.println(ok ? "Vet updated." : "Update failed.");
    }

    // ---------- DELETE (safe confirmation flow) :contentReference[oaicite:31]{index=31}
    private void deleteOwnerSafe() {
        System.out.print("Owner ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Owner owner = ownerDAO.getOwnerById(id);
        if (owner == null) { System.out.println("Not found."); return; }

        System.out.println("Will be deleted: " + owner);
        System.out.print("Are you sure? (yes/no): ");
        String c = scanner.nextLine();
        if (!c.equalsIgnoreCase("yes")) { System.out.println("Deletion cancelled."); return; }

        boolean ok = ownerDAO.deleteOwner(id);
        System.out.println(ok ? "Owner deleted." : "Delete failed.");
    }

    private void deletePetSafe() {
        System.out.print("Pet ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Pet pet = petDAO.getPetById(id);
        if (pet == null) { System.out.println("Not found."); return; }

        System.out.println("Will be deleted: " + pet);
        System.out.print("Are you sure? (yes/no): ");
        String c = scanner.nextLine();
        if (!c.equalsIgnoreCase("yes")) { System.out.println("Deletion cancelled."); return; }

        boolean ok = petDAO.deletePet(id);
        System.out.println(ok ? "Pet deleted." : "Delete failed.");
    }

    private void deleteVetSafe() {
        System.out.print("Vet ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Veterinarian vet = vetDAO.getVeterinarianById(id);
        if (vet == null) { System.out.println("Not found."); return; }

        System.out.println("Will be deleted: " + vet);
        System.out.print("Are you sure? (yes/no): ");
        String c = scanner.nextLine();
        if (!c.equalsIgnoreCase("yes")) { System.out.println("Deletion cancelled."); return; }

        boolean ok = vetDAO.deleteVeterinarian(id);
        System.out.println(ok ? "Vet deleted." : "Delete failed.");
    }

    // ---------- SEARCH ----------
    private void searchPetsByName() {
        System.out.print("Pet name part: ");
        String part = scanner.nextLine();
        List<Pet> pets = petDAO.searchPetsByName(part); // ILIKE + % :contentReference[oaicite:32]{index=32}
        System.out.println("Found: " + pets.size());
        for (Pet p : pets) System.out.println(p);
    }

    private void searchPetsByMaxAge() {
        System.out.print("Max age: ");
        int maxAge = Integer.parseInt(scanner.nextLine());
        List<Pet> pets = petDAO.searchPetsByMaxAge(maxAge); // numeric
        System.out.println("Found: " + pets.size());
        for (Pet p : pets) System.out.println(p);
    }

    private void searchVetsBySalaryRange() {
        System.out.print("Min salary: ");
        double min = Double.parseDouble(scanner.nextLine());
        System.out.print("Max salary: ");
        double max = Double.parseDouble(scanner.nextLine());

        List<Veterinarian> vets = vetDAO.searchBySalaryRange(min, max); // BETWEEN :contentReference[oaicite:33]{index=33}
        System.out.println("Found: " + vets.size());
        for (Veterinarian v : vets) System.out.println(v);
    }

    private void searchVetsByMinSalary() {
        System.out.print("Min salary: ");
        double min = Double.parseDouble(scanner.nextLine());

        List<Veterinarian> vets = vetDAO.searchByMinSalary(min); // >= :contentReference[oaicite:34]{index=34}
        System.out.println("Found: " + vets.size());
        for (Veterinarian v : vets) System.out.println(v);
    }

    // ---------- POLYMORPHISM DEMO ----------
    private void polymorphismDemo() {
        System.out.println("\n--- POLYMORPHISM DEMO ---");
        // берём 1 owner и 1 vet из БД, если есть
        List<Owner> owners = ownerDAO.getAllOwners();
        List<Veterinarian> vets = vetDAO.getAllVeterinarians();

        if (!owners.isEmpty()) {
            ClinicPerson p = owners.get(0);
            p.introduce();
        } else {
            System.out.println("No owners to demonstrate.");
        }

        if (!vets.isEmpty()) {
            ClinicPerson p = vets.get(0);
            p.introduce();
        } else {
            System.out.println("No veterinarians to demonstrate.");
        }
    }
}
