package models;

import java.sql.*;

public class Doctor extends Person {

    private String specialization;
    private int    experience;
    private String licenseNo;

    // Constructor
    public Doctor(int personID, String firstName, String lastName, String phone,
                  String specialization, int experience, String licenseNo) {
        super(personID, firstName, lastName, phone);
        this.specialization = specialization;
        this.experience     = experience;
        this.licenseNo      = licenseNo;
    }

    // Getters
    public String getSpecialization() { return specialization; }
    public int    getExperience()     { return experience;     }
    public String getLicenseNo()      { return licenseNo;      }

    // Setters
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setExperience(int experience)            { this.experience     = experience;     }
    public void setLicenseNo(String licenseNo)           { this.licenseNo      = licenseNo;      }

    // CREATE
    public static void insert(Connection con, int personID, String firstName,
                               String lastName, String phone, String specialization,
                               int experience, String licenseNo) {

        Person.insert(con, personID, firstName, lastName, phone);

        String sql = "INSERT INTO DOCTOR VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personID);
            ps.setString(2, specialization);
            ps.setInt(3, experience);
            ps.setString(4, licenseNo);
            ps.executeUpdate();

            System.out.println("Doctor inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                     "D.specialization, D.experience, D.licenseNo "          +
                     "FROM PERSON P JOIN DOCTOR D ON P.personID = D.doctorID";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- DOCTOR TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("personID")          + " | " +
                    rs.getString("firstName")      + " | " +
                    rs.getString("lastName")       + " | " +
                    rs.getString("phone")          + " | " +
                    rs.getString("specialization") + " | " +
                    rs.getInt("experience")        + " yrs | " +
                    rs.getString("licenseNo")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int doctorID) {

        String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                     "D.specialization, D.experience, D.licenseNo "          +
                     "FROM PERSON P JOIN DOCTOR D ON P.personID = D.doctorID " +
                     "WHERE D.doctorID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("personID")          + " | " +
                    rs.getString("firstName")      + " | " +
                    rs.getString("lastName")       + " | " +
                    rs.getString("phone")          + " | " +
                    rs.getString("specialization") + " | " +
                    rs.getInt("experience")        + " yrs | " +
                    rs.getString("licenseNo")
                );
            } else {
                System.out.println("No doctor found with ID: " + doctorID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int doctorID, String firstName,
                               String lastName, String phone, String specialization,
                               int experience, String licenseNo) {

        Person.update(con, doctorID, firstName, lastName, phone);

        String sql = "UPDATE DOCTOR SET specialization = ?, experience = ?, " +
                     "licenseNo = ? WHERE doctorID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, specialization);
            ps.setInt(2, experience);
            ps.setString(3, licenseNo);
            ps.setInt(4, doctorID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Doctor updated successfully."
                : "No doctor found with ID: " + doctorID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int doctorID) {

        String sql = "DELETE FROM DOCTOR WHERE doctorID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorID);
            ps.executeUpdate();
            System.out.println("Doctor deleted successfully.");

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }

        Person.delete(con, doctorID);
    }
}