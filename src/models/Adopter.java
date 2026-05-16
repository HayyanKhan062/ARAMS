package models;

import java.sql.*;

public class Adopter extends Person {

    private String street;
    private String city;
    private String province;
    private String postalCode;
    private String email;

    // Constructor
    public Adopter(int personID, String firstName, String lastName, String phone,
                   String street, String city, String province,
                   String postalCode, String email) {
        super(personID, firstName, lastName, phone);
        this.street     = street;
        this.city       = city;
        this.province   = province;
        this.postalCode = postalCode;
        this.email      = email;
    }

    // Getters
    public String getStreet()     { return street;     }
    public String getCity()       { return city;       }
    public String getProvince()   { return province;   }
    public String getPostalCode() { return postalCode; }
    public String getEmail()      { return email;      }

    // Setters
    public void setStreet(String street)         { this.street     = street;     }
    public void setCity(String city)             { this.city       = city;       }
    public void setProvince(String province)     { this.province   = province;   }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public void setEmail(String email)           { this.email      = email;      }

    // CREATE
    public static void insert(Connection con, int personID, String firstName,
                               String lastName, String phone, String street,
                               String city, String province,
                               String postalCode, String email) {

        Person.insert(con, personID, firstName, lastName, phone);

        String sql = "INSERT INTO ADOPTER VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personID);
            ps.setString(2, street);
            ps.setString(3, city);
            ps.setString(4, province);
            ps.setString(5, postalCode);
            ps.setString(6, email);
            ps.executeUpdate();

            System.out.println("Adopter inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                     "A.street, A.city, A.province, A.postalCode, A.email "  +
                     "FROM PERSON P JOIN ADOPTER A ON P.personID = A.adopterID";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- ADOPTER TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("personID")      + " | " +
                    rs.getString("firstName")  + " | " +
                    rs.getString("lastName")   + " | " +
                    rs.getString("phone")      + " | " +
                    rs.getString("street")     + " | " +
                    rs.getString("city")       + " | " +
                    rs.getString("province")   + " | " +
                    rs.getString("postalCode") + " | " +
                    rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int adopterID) {

        String sql = "SELECT P.personID, P.firstName, P.lastName, P.phone, " +
                     "A.street, A.city, A.province, A.postalCode, A.email "  +
                     "FROM PERSON P JOIN ADOPTER A ON P.personID = A.adopterID " +
                     "WHERE A.adopterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adopterID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("personID")      + " | " +
                    rs.getString("firstName")  + " | " +
                    rs.getString("lastName")   + " | " +
                    rs.getString("phone")      + " | " +
                    rs.getString("street")     + " | " +
                    rs.getString("city")       + " | " +
                    rs.getString("province")   + " | " +
                    rs.getString("postalCode") + " | " +
                    rs.getString("email")
                );
            } else {
                System.out.println("No adopter found with ID: " + adopterID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int adopterID, String firstName,
                               String lastName, String phone, String street,
                               String city, String province,
                               String postalCode, String email) {

        Person.update(con, adopterID, firstName, lastName, phone);

        String sql = "UPDATE ADOPTER SET street = ?, city = ?, province = ?, " +
                     "postalCode = ?, email = ? WHERE adopterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, street);
            ps.setString(2, city);
            ps.setString(3, province);
            ps.setString(4, postalCode);
            ps.setString(5, email);
            ps.setInt(6, adopterID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Adopter updated successfully."
                : "No adopter found with ID: " + adopterID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int adopterID) {

        String sql = "DELETE FROM ADOPTER WHERE adopterID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adopterID);
            ps.executeUpdate();
            System.out.println("Adopter deleted successfully.");

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }

        Person.delete(con, adopterID);
    }
}