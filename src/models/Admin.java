package models;

import java.sql.*;

public class Admin {

    private int    adminID;
    private String adminRole;
    private String username;
    private String password;
    private String phone;
    private String email;

    // Constructor
    public Admin(int adminID, String adminRole, String username,
                 String password, String phone, String email) {
        this.adminID   = adminID;
        this.adminRole = adminRole;
        this.username  = username;
        this.password  = password;
        this.phone     = phone;
        this.email     = email;
    }

    // Getters
    public int    getAdminID()   { return adminID;   }
    public String getAdminRole() { return adminRole; }
    public String getUsername()  { return username;  }
    public String getPassword()  { return password;  }
    public String getPhone()     { return phone;     }
    public String getEmail()     { return email;     }

    // Setters
    public void setAdminRole(String adminRole) { this.adminRole = adminRole; }
    public void setUsername(String username)   { this.username  = username;  }
    public void setPassword(String password)   { this.password  = password;  }
    public void setPhone(String phone)         { this.phone     = phone;     }
    public void setEmail(String email)         { this.email     = email;     }

    // CREATE
    public static void insert(Connection con, int adminID, String adminRole,
                               String username, String password,
                               String phone, String email) {

        String sql = "INSERT INTO ADMIN VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adminID);
            ps.setString(2, adminRole);
            ps.setString(3, username);
            ps.setString(4, password);
            ps.setString(5, phone);
            ps.setString(6, email);
            ps.executeUpdate();

            System.out.println("Admin inserted successfully.");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    // READ ALL
    public static void selectAll(Connection con) {

        String sql = "SELECT * FROM ADMIN";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\n--- ADMIN TABLE ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("adminID")       + " | " +
                    rs.getString("adminRole")  + " | " +
                    rs.getString("username")   + " | " +
                    rs.getString("phone")      + " | " +
                    rs.getString("email")
                );
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // READ ONE
    public static void selectByID(Connection con, int adminID) {

        String sql = "SELECT * FROM ADMIN WHERE adminID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adminID);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("adminID")       + " | " +
                    rs.getString("adminRole")  + " | " +
                    rs.getString("username")   + " | " +
                    rs.getString("phone")      + " | " +
                    rs.getString("email")
                );
            } else {
                System.out.println("No admin found with ID: " + adminID);
            }

        } catch (SQLException e) {
            System.out.println("Select failed: " + e.getMessage());
        }
    }

    // UPDATE
    public static void update(Connection con, int adminID, String adminRole,
                               String username, String password,
                               String phone, String email) {

        String sql = "UPDATE ADMIN SET adminRole = ?, username = ?, password = ?, " +
                     "phone = ?, email = ? WHERE adminID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, adminRole);
            ps.setString(2, username);
            ps.setString(3, password);
            ps.setString(4, phone);
            ps.setString(5, email);
            ps.setInt(6, adminID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Admin updated successfully."
                : "No admin found with ID: " + adminID);

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    // DELETE
    public static void delete(Connection con, int adminID) {

        String sql = "DELETE FROM ADMIN WHERE adminID = ?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, adminID);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0
                ? "Admin deleted successfully."
                : "No admin found with ID: " + adminID);

        } catch (SQLException e) {
            System.out.println("Delete failed: " + e.getMessage());
        }
    }
}