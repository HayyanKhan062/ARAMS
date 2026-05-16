package models;

import java.sql.*;

public class Person {

    private int personID;
    private String firstName;
    private String lastName;
    private String phone;

    // Constructor
    public Person(int personID, String firstName, String lastName, String phone) {
        this.personID  = personID;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.phone     = phone;
    }

    // Getters
    public int    getPersonID()  { return personID;  }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public String getPhone()     { return phone;     }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName)   { this.lastName  = lastName;  }
    public void setPhone(String phone)         { this.phone     = phone;     }

    // CREATE
    public static void insert(Connection con, int personID, String firstName,
                               String lastName, String phone) {

        String sql = "INSERT INTO PERSON VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personID);
            ps.setString(2, firstName);
            ps.setString(3, lastName);
            ps.setString(4, phone);
            ps.executeUpdate();

            System.out.println("Person inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT * FROM PERSON";

        try (Statement st     = con.createStatement();
             ResultSet rs     = st.executeQuery(sql)) {

            System.out.println("\n--- PERSON TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("personID")     + " | " +
                    rs.getString("firstName") + " | " +
                    rs.getString("lastName")  + " | " +
                    rs.getString("phone")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int personID) {

        String sql = "SELECT * FROM PERSON WHERE personID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("personID")     + " | " +
                    rs.getString("firstName") + " | " +
                    rs.getString("lastName")  + " | " +
                    rs.getString("phone")
                );
            } else {
                System.out.println("No person found with ID: " + personID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int personID, String firstName,
                               String lastName, String phone) {

        String sql = "UPDATE PERSON SET firstName = ?, lastName = ?, phone = ? " +
                     "WHERE personID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, firstName);
            ps.setString(2, lastName);
            ps.setString(3, phone);
            ps.setInt(4, personID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Person updated successfully."
                : "No person found with ID: " + personID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int personID) {

        String sql = "DELETE FROM PERSON WHERE personID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Person deleted successfully."
                : "No person found with ID: " + personID);

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}