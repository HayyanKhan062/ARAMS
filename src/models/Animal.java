package models;

import java.sql.*;

public class Animal {

    private int    animalID;
    private String name;
    private String species;
    private String breed;
    private Date   rescueDate;
    private String gender;
    private String healthStatus;
    private String adoptionStatus;
    private int    shelterID;

    // Constructor
    public Animal(int animalID, String name, String species, String breed,
                  Date rescueDate, String gender, String healthStatus,
                  String adoptionStatus, int shelterID) {
        this.animalID      = animalID;
        this.name          = name;
        this.species       = species;
        this.breed         = breed;
        this.rescueDate    = rescueDate;
        this.gender        = gender;
        this.healthStatus  = healthStatus;
        this.adoptionStatus = adoptionStatus;
        this.shelterID     = shelterID;
    }

    // Getters
    public int    getAnimalID()       { return animalID;       }
    public String getName()           { return name;           }
    public String getSpecies()        { return species;        }
    public String getBreed()          { return breed;          }
    public Date   getRescueDate()     { return rescueDate;     }
    public String getGender()         { return gender;         }
    public String getHealthStatus()   { return healthStatus;   }
    public String getAdoptionStatus() { return adoptionStatus; }
    public int    getShelterID()      { return shelterID;      }

    // Setters
    public void setName(String name)                   { this.name           = name;           }
    public void setSpecies(String species)             { this.species        = species;        }
    public void setBreed(String breed)                 { this.breed          = breed;          }
    public void setRescueDate(Date rescueDate)         { this.rescueDate     = rescueDate;     }
    public void setGender(String gender)               { this.gender         = gender;         }
    public void setHealthStatus(String healthStatus)   { this.healthStatus   = healthStatus;   }
    public void setAdoptionStatus(String adoptionStatus){ this.adoptionStatus = adoptionStatus; }
    public void setShelterID(int shelterID)            { this.shelterID      = shelterID;      }

    // CREATE
    public static void insert(Connection con, int animalID, String name,
                               String species, String breed, Date rescueDate,
                               String gender, String healthStatus,
                               String adoptionStatus, int shelterID) {

        String sql = "INSERT INTO ANIMAL VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, animalID);
            ps.setString(2, name);
            ps.setString(3, species);
            ps.setString(4, breed);
            ps.setDate(5, rescueDate);
            ps.setString(6, gender);
            ps.setString(7, healthStatus);
            ps.setString(8, adoptionStatus);
            ps.setInt(9, shelterID);
            ps.executeUpdate();

            System.out.println("Animal inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT * FROM ANIMAL";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- ANIMAL TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("animalID")          + " | " +
                    rs.getString("name")           + " | " +
                    rs.getString("species")        + " | " +
                    rs.getString("breed")          + " | " +
                    rs.getDate("rescueDate")       + " | " +
                    rs.getString("gender")         + " | " +
                    rs.getString("healthStatus")   + " | " +
                    rs.getString("adoptionStatus") + " | " +
                    rs.getInt("shelterID")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int animalID) {

        String sql = "SELECT * FROM ANIMAL WHERE animalID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, animalID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("animalID")          + " | " +
                    rs.getString("name")           + " | " +
                    rs.getString("species")        + " | " +
                    rs.getString("breed")          + " | " +
                    rs.getDate("rescueDate")       + " | " +
                    rs.getString("gender")         + " | " +
                    rs.getString("healthStatus")   + " | " +
                    rs.getString("adoptionStatus") + " | " +
                    rs.getInt("shelterID")
                );
            } else {
                System.out.println("No animal found with ID: " + animalID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int animalID, String name,
                               String species, String breed, Date rescueDate,
                               String gender, String healthStatus,
                               String adoptionStatus, int shelterID) {

        String sql = "UPDATE ANIMAL SET name = ?, species = ?, breed = ?, " +
                     "rescueDate = ?, gender = ?, healthStatus = ?, "        +
                     "adoptionStatus = ?, shelterID = ? WHERE animalID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, species);
            ps.setString(3, breed);
            ps.setDate(4, rescueDate);
            ps.setString(5, gender);
            ps.setString(6, healthStatus);
            ps.setString(7, adoptionStatus);
            ps.setInt(8, shelterID);
            ps.setInt(9, animalID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Animal updated successfully."
                : "No animal found with ID: " + animalID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int animalID) {

        String sql = "DELETE FROM ANIMAL WHERE animalID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, animalID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Animal deleted successfully."
                : "No animal found with ID: " + animalID);

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}