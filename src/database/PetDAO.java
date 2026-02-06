package database;

import model.Pet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PetDAO {

    public boolean insertPet(Pet pet) {
        String sql = "INSERT INTO pets (name, species, age, weight_kg, owner_id) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, pet.getName());
            st.setString(2, pet.getSpecies());
            st.setInt(3, pet.getAge());
            st.setDouble(4, pet.getWeightKg());
            st.setInt(5, pet.getOwnerId());

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Insert pet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public List<Pet> getAllPets() {
        List<Pet> list = new ArrayList<>();
        String sql = "SELECT * FROM pets ORDER BY pet_id";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractPet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Get all pets failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    public Pet getPetById(int petId) {
        String sql = "SELECT * FROM pets WHERE pet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return null;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, petId);
            ResultSet rs = st.executeQuery();

            Pet pet = null;
            if (rs.next()) pet = extractPet(rs);

            rs.close();
            st.close();
            return pet;
        } catch (SQLException e) {
            System.out.println("Get pet by id failed: " + e.getMessage());
            return null;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean updatePet(Pet pet) {
        String sql = "UPDATE pets SET name=?, species=?, age=?, weight_kg=?, owner_id=? WHERE pet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, pet.getName());
            st.setString(2, pet.getSpecies());
            st.setInt(3, pet.getAge());
            st.setDouble(4, pet.getWeightKg());
            st.setInt(5, pet.getOwnerId());
            st.setInt(6, pet.getPetId()); // WHERE

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Update pet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean deletePet(int petId) {
        String sql = "DELETE FROM pets WHERE pet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, petId);
            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Delete pet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Search by name: ILIKE + %wildcards% :contentReference[oaicite:19]{index=19}
    public List<Pet> searchPetsByName(String namePart) {
        List<Pet> list = new ArrayList<>();
        String sql = "SELECT * FROM pets WHERE name ILIKE ? ORDER BY name";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, "%" + namePart + "%");
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractPet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search pets by name failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    // numeric search: age <= ?
    public List<Pet> searchPetsByMaxAge(int maxAge) {
        List<Pet> list = new ArrayList<>();
        String sql = "SELECT * FROM pets WHERE age <= ? ORDER BY age";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, maxAge);
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractPet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search pets by age failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    private Pet extractPet(ResultSet rs) throws SQLException {
        return new Pet(
                rs.getInt("pet_id"),
                rs.getString("name"),
                rs.getString("species"),
                rs.getInt("age"),
                rs.getDouble("weight_kg"),
                rs.getInt("owner_id")
        );
    }
}
