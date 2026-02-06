package database;

import model.Owner;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OwnerDAO {

    public boolean insertOwner(Owner owner) {
        String sql = "INSERT INTO owners (full_name, phone, address) VALUES (?, ?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, owner.getFullName());
            st.setString(2, owner.getPhone());
            st.setString(3, owner.getAddress());

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Insert owner failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public List<Owner> getAllOwners() {
        List<Owner> list = new ArrayList<>();
        String sql = "SELECT * FROM owners ORDER BY owner_id";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                list.add(extractOwner(rs));
            }
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Get all owners failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    public Owner getOwnerById(int ownerId) {
        String sql = "SELECT * FROM owners WHERE owner_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return null;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, ownerId);
            ResultSet rs = st.executeQuery();

            Owner owner = null;
            if (rs.next()) owner = extractOwner(rs);

            rs.close();
            st.close();
            return owner;
        } catch (SQLException e) {
            System.out.println("Get owner by id failed: " + e.getMessage());
            return null;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean updateOwner(Owner owner) {
        String sql = "UPDATE owners SET full_name=?, phone=?, address=? WHERE owner_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, owner.getFullName());
            st.setString(2, owner.getPhone());
            st.setString(3, owner.getAddress());
            st.setInt(4, owner.getId()); // WHERE clause важна :contentReference[oaicite:17]{index=17}

            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Update owner failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public boolean deleteOwner(int ownerId) {
        String sql = "DELETE FROM owners WHERE owner_id = ?";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return false;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setInt(1, ownerId);
            int rows = st.executeUpdate();
            st.close();
            return rows > 0;
        } catch (SQLException e) {
            System.out.println("Delete owner failed: " + e.getMessage());
            return false;
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    // Search by name using ILIKE + %wildcards% :contentReference[oaicite:18]{index=18}
    public List<Owner> searchOwnersByName(String namePart) {
        List<Owner> list = new ArrayList<>();
        String sql = "SELECT * FROM owners WHERE full_name ILIKE ? ORDER BY full_name";
        Connection conn = DatabaseConnection.getConnection();
        if (conn == null) return list;

        try {
            PreparedStatement st = conn.prepareStatement(sql);
            st.setString(1, "%" + namePart + "%");
            ResultSet rs = st.executeQuery();
            while (rs.next()) list.add(extractOwner(rs));
            rs.close();
            st.close();
        } catch (SQLException e) {
            System.out.println("Search owners failed: " + e.getMessage());
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
        return list;
    }

    private Owner extractOwner(ResultSet rs) throws SQLException {
        return new Owner(
                rs.getInt("owner_id"),
                rs.getString("full_name"),
                rs.getString("phone"),
                rs.getString("address")
        );
    }
}
