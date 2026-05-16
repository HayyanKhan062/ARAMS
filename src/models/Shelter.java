package models;

import java.sql.*;

public class Shelter {

    private int    shelterID;
    private String name;
    private String location;
    private int    capacity;

    // Constructor
    public Shelter(int shelterID, String name, String location, int capacity) {
        this.shelterID = shelterID;
        this.name      = name;
        this.location  = location;
        this.capacity  = capacity;
    }

    // Getters
    public int    getShelterID() { return shelterID; }
    public String getName()      { return name;      }
    public String getLocation()  { return location;  }
    public int    getCapacity()  { return capacity;  }

    // Setters
    public void setName(String name)         { this.name     = name;     }
    public void setLocation(String location) { this.location = location; }
    public void setCapacity(int capacity)    { this.capacity = capacity; }

    // CREATE
    public static void insert(Connection con, int shelterID, String name,
                               String location, int capacity) {

        String sql = "INSERT INTO SHELTER VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shelterID);
            ps.setString(2, name);
            ps.setString(3, location);
            ps.setInt(4, capacity);
            ps.executeUpdate();

            System.out.println("Shelter inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT * FROM SHELTER";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- SHELTER TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("shelterID")   + " | " +
                    rs.getString("name")     + " | " +
                    rs.getString("location") + " | " +
                    rs.getInt("capacity")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int shelterID) {

        String sql = "SELECT * FROM SHELTER WHERE shelterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shelterID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("shelterID")   + " | " +
                    rs.getString("name")     + " | " +
                    rs.getString("location") + " | " +
                    rs.getInt("capacity")
                );
            } else {
                System.out.println("No shelter found with ID: " + shelterID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int shelterID, String name,
                               String location, int capacity) {

        String sql = "UPDATE SHELTER SET name = ?, location = ?, capacity = ? " +
                     "WHERE shelterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, location);
            ps.setInt(3, capacity);
            ps.setInt(4, shelterID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Shelter updated successfully."
                : "No shelter found with ID: " + shelterID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int shelterID) {

        String sql = "DELETE FROM SHELTER WHERE shelterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, shelterID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Shelter deleted successfully."
                : "No shelter found with ID: " + shelterID);

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}