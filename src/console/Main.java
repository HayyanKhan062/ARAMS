package console;

import db.OracleConnection;
import models.*;

import java.sql.Connection;
import java.sql.Date;
import java.util.Scanner;

public class Main {

    static Connection con = OracleConnection.getConnection();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========================================");
            System.out.println("   ANIMAL RESCUE & ADOPTION SYSTEM     ");
            System.out.println("========================================");
            System.out.println(" 1. Manage Persons");
            System.out.println(" 2. Manage Doctors");
            System.out.println(" 3. Manage Adopters");
            System.out.println(" 4. Manage Admins");
            System.out.println(" 5. Manage Shelters");
            System.out.println(" 6. Manage Animals");
            System.out.println(" 0. Exit");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> personMenu();
                case 2 -> doctorMenu();
                case 3 -> adopterMenu();
                case 4 -> adminMenu();
                case 5 -> shelterMenu();
                case 6 -> animalMenu();
                case 0 -> System.out.println("Exiting ARAMS. Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);
    }

    // ==================== PERSON MENU ====================
    static void personMenu() {

        int choice;

        do {
            System.out.println("\n--- PERSON MENU ---");
            System.out.println(" 1. Add Person");
            System.out.println(" 2. View All Persons");
            System.out.println(" 3. View Person by ID");
            System.out.println(" 4. Update Person");
            System.out.println(" 5. Delete Person");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Person ID   : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("First Name  : "); String fn = scanner.nextLine();
                    System.out.print("Last Name   : "); String ln = scanner.nextLine();
                    System.out.print("Phone       : "); String ph = scanner.nextLine();
                    Person.insert(con, id, fn, ln, ph);
                }

                case 2 -> Person.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Person ID: ");
                    Person.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Person ID to update : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New First Name      : "); String fn = scanner.nextLine();
                    System.out.print("New Last Name       : "); String ln = scanner.nextLine();
                    System.out.print("New Phone           : "); String ph = scanner.nextLine();
                    Person.update(con, id, fn, ln, ph);
                }

                case 5 -> {
                    System.out.print("Enter Person ID to delete: ");
                    Person.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ==================== DOCTOR MENU ====================
    static void doctorMenu() {

        int choice;

        do {
            System.out.println("\n--- DOCTOR MENU ---");
            System.out.println(" 1. Add Doctor");
            System.out.println(" 2. View All Doctors");
            System.out.println(" 3. View Doctor by ID");
            System.out.println(" 4. Update Doctor");
            System.out.println(" 5. Delete Doctor");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Person ID       : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("First Name      : "); String fn = scanner.nextLine();
                    System.out.print("Last Name       : "); String ln = scanner.nextLine();
                    System.out.print("Phone           : "); String ph = scanner.nextLine();
                    System.out.print("Specialization  : "); String sp = scanner.nextLine();
                    System.out.print("Experience (yrs): "); int exp = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("License No      : "); String lic = scanner.nextLine();
                    Doctor.insert(con, id, fn, ln, ph, sp, exp, lic);
                }

                case 2 -> Doctor.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Doctor ID: ");
                    Doctor.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Doctor ID to update : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New First Name      : "); String fn = scanner.nextLine();
                    System.out.print("New Last Name       : "); String ln = scanner.nextLine();
                    System.out.print("New Phone           : "); String ph = scanner.nextLine();
                    System.out.print("New Specialization  : "); String sp = scanner.nextLine();
                    System.out.print("New Experience (yrs): "); int exp = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New License No      : "); String lic = scanner.nextLine();
                    Doctor.update(con, id, fn, ln, ph, sp, exp, lic);
                }

                case 5 -> {
                    System.out.print("Enter Doctor ID to delete: ");
                    Doctor.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ==================== ADOPTER MENU ====================
    static void adopterMenu() {

        int choice;

        do {
            System.out.println("\n--- ADOPTER MENU ---");
            System.out.println(" 1. Add Adopter");
            System.out.println(" 2. View All Adopters");
            System.out.println(" 3. View Adopter by ID");
            System.out.println(" 4. Update Adopter");
            System.out.println(" 5. Delete Adopter");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Person ID   : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("First Name  : "); String fn = scanner.nextLine();
                    System.out.print("Last Name   : "); String ln = scanner.nextLine();
                    System.out.print("Phone       : "); String ph = scanner.nextLine();
                    System.out.print("Street      : "); String st = scanner.nextLine();
                    System.out.print("City        : "); String ci = scanner.nextLine();
                    System.out.print("Province    : "); String pr = scanner.nextLine();
                    System.out.print("Postal Code : "); String pc = scanner.nextLine();
                    System.out.print("Email       : "); String em = scanner.nextLine();
                    Adopter.insert(con, id, fn, ln, ph, st, ci, pr, pc, em);
                }

                case 2 -> Adopter.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Adopter ID: ");
                    Adopter.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Adopter ID to update : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New First Name       : "); String fn = scanner.nextLine();
                    System.out.print("New Last Name        : "); String ln = scanner.nextLine();
                    System.out.print("New Phone            : "); String ph = scanner.nextLine();
                    System.out.print("New Street           : "); String st = scanner.nextLine();
                    System.out.print("New City             : "); String ci = scanner.nextLine();
                    System.out.print("New Province         : "); String pr = scanner.nextLine();
                    System.out.print("New Postal Code      : "); String pc = scanner.nextLine();
                    System.out.print("New Email            : "); String em = scanner.nextLine();
                    Adopter.update(con, id, fn, ln, ph, st, ci, pr, pc, em);
                }

                case 5 -> {
                    System.out.print("Enter Adopter ID to delete: ");
                    Adopter.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ==================== ADMIN MENU ====================
    static void adminMenu() {

        int choice;

        do {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println(" 1. Add Admin");
            System.out.println(" 2. View All Admins");
            System.out.println(" 3. View Admin by ID");
            System.out.println(" 4. Update Admin");
            System.out.println(" 5. Delete Admin");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Admin ID   : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Role       : "); String role = scanner.nextLine();
                    System.out.print("Username   : "); String user = scanner.nextLine();
                    System.out.print("Password   : "); String pass = scanner.nextLine();
                    System.out.print("Phone      : "); String ph   = scanner.nextLine();
                    System.out.print("Email      : "); String em   = scanner.nextLine();
                    Admin.insert(con, id, role, user, pass, ph, em);
                }

                case 2 -> Admin.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Admin ID: ");
                    Admin.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Admin ID to update : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Role           : "); String role = scanner.nextLine();
                    System.out.print("New Username       : "); String user = scanner.nextLine();
                    System.out.print("New Password       : "); String pass = scanner.nextLine();
                    System.out.print("New Phone          : "); String ph   = scanner.nextLine();
                    System.out.print("New Email          : "); String em   = scanner.nextLine();
                    Admin.update(con, id, role, user, pass, ph, em);
                }

                case 5 -> {
                    System.out.print("Enter Admin ID to delete: ");
                    Admin.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ==================== SHELTER MENU ====================
    static void shelterMenu() {

        int choice;

        do {
            System.out.println("\n--- SHELTER MENU ---");
            System.out.println(" 1. Add Shelter");
            System.out.println(" 2. View All Shelters");
            System.out.println(" 3. View Shelter by ID");
            System.out.println(" 4. Update Shelter");
            System.out.println(" 5. Delete Shelter");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Shelter ID : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name       : "); String nm  = scanner.nextLine();
                    System.out.print("Location   : "); String loc = scanner.nextLine();
                    System.out.print("Capacity   : "); int cap = scanner.nextInt();
                    Shelter.insert(con, id, nm, loc, cap);
                }

                case 2 -> Shelter.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Shelter ID: ");
                    Shelter.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Shelter ID to update : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Name             : "); String nm  = scanner.nextLine();
                    System.out.print("New Location         : "); String loc = scanner.nextLine();
                    System.out.print("New Capacity         : "); int cap = scanner.nextInt();
                    Shelter.update(con, id, nm, loc, cap);
                }

                case 5 -> {
                    System.out.print("Enter Shelter ID to delete: ");
                    Shelter.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

    // ==================== ANIMAL MENU ====================
    static void animalMenu() {

        int choice;

        do {
            System.out.println("\n--- ANIMAL MENU ---");
            System.out.println(" 1. Add Animal");
            System.out.println(" 2. View All Animals");
            System.out.println(" 3. View Animal by ID");
            System.out.println(" 4. Update Animal");
            System.out.println(" 5. Delete Animal");
            System.out.println(" 0. Back");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Animal ID        : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Name             : "); String nm  = scanner.nextLine();
                    System.out.print("Species          : "); String sp  = scanner.nextLine();
                    System.out.print("Breed            : "); String br  = scanner.nextLine();
                    System.out.print("Rescue Date      : "); String rd  = scanner.nextLine();
                    System.out.print("Gender (M/F/U)   : "); String gn  = scanner.nextLine();
                    System.out.print("Health Status    : "); String hs  = scanner.nextLine();
                    System.out.print("Adoption Status  : "); String as  = scanner.nextLine();
                    System.out.print("Shelter ID       : "); int sid = scanner.nextInt();
                    Animal.insert(con, id, nm, sp, br,
                            Date.valueOf(rd), gn, hs, as, sid);
                }

                case 2 -> Animal.selectAll(con);

                case 3 -> {
                    System.out.print("Enter Animal ID: ");
                    Animal.selectByID(con, scanner.nextInt());
                }

                case 4 -> {
                    System.out.print("Animal ID to update  : "); int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Name             : "); String nm  = scanner.nextLine();
                    System.out.print("New Species          : "); String sp  = scanner.nextLine();
                    System.out.print("New Breed            : "); String br  = scanner.nextLine();
                    System.out.print("New Rescue Date      : "); String rd  = scanner.nextLine();
                    System.out.print("New Gender (M/F/U)   : "); String gn  = scanner.nextLine();
                    System.out.print("New Health Status    : "); String hs  = scanner.nextLine();
                    System.out.print("New Adoption Status  : "); String as  = scanner.nextLine();
                    System.out.print("New Shelter ID       : "); int sid = scanner.nextInt();
                    Animal.update(con, id, nm, sp, br,
                            Date.valueOf(rd), gn, hs, as, sid);
                }

                case 5 -> {
                    System.out.print("Enter Animal ID to delete: ");
                    Animal.delete(con, scanner.nextInt());
                }

                case 0 -> System.out.println("Going back...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }
}