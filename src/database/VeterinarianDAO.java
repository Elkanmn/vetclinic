package database;

import model.Veterinarian;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeterinarianDAO {

    public boolean insertVeterinarian(Veterinarian vet) {
        String sql = "INSERT INTO veterinarians (full_name, specialization, salary, experience_years) VALUES (?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, vet.getFullName());
            st.setString(2, vet.getSpecialization());
            st.setDouble(3, vet.getSalary());
            st.setInt(4, vet.getExperienceYears());

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Insert vet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public List<Veterinarian> getAllVeterinarians() {
        List<Veterinarian> list = new ArrayList<>();
        String sql = "SELECT * FROM veterinarians ORDER BY vet_id";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractVet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Get all vets failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    public Veterinarian getVeterinarianById(int vetId) {
        String sql = "SELECT * FROM veterinarians WHERE vet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return null;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, vetId);
            ResultSet rs = st.executeQuery();

            Veterinarian vet = null;
            if (rs.next()) vet = extractVet(rs);

            rs.close();
            st.close();
            return vet;
        } catch (SQLException e) {
            System.out.println("Get vet by id failed: " + e.getMessage());
            return null;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean updateVeterinarian(Veterinarian vet) {
        String sql = "UPDATE veterinarians SET full_name=?, specialization=?, salary=?, experience_years=? WHERE vet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, vet.getFullName());
            st.setString(2, vet.getSpecialization());
            st.setDouble(3, vet.getSalary());
            st.setInt(4, vet.getExperienceYears());
            st.setInt(5, vet.getId());

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Update vet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean deleteVeterinarian(int vetId) {
        String sql = "DELETE FROM veterinarians WHERE vet_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, vetId);
            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Delete vet failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Search by salary range (BETWEEN, inclusive) :contentReference[oaicite:22]{index=22}
    public List<Veterinarian> searchBySalaryRange(double minSalary, double maxSalary) {
        List<Veterinarian> list = new ArrayList<>();
        String sql = "SELECT * FROM veterinarians WHERE salary BETWEEN ? AND ? ORDER BY salary DESC";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setDouble(1, minSalary);
            st.setDouble(2, maxSalary);
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractVet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search by salary range failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    // Search by min salary (>=) :contentReference[oaicite:23]{index=23}
    public List<Veterinarian> searchByMinSalary(double minSalary) {
        List<Veterinarian> list = new ArrayList<>();
        String sql = "SELECT * FROM veterinarians WHERE salary >= ? ORDER BY salary DESC";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setDouble(1, minSalary);
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractVet(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search by min salary failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    private Veterinarian extractVet(ResultSet rs) throws SQLException {
        return new Veterinarian(
                rs.getInt("vet_id"),
                rs.getString("full_name"),
                rs.getString("specialization"),
                rs.getDouble("salary"),
                rs.getInt("experience_years")
        );
    }
}
