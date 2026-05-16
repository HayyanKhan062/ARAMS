# ARAMS - Animal Rescue & Adoption Management System

## Overview
ARAMS is a database-based application for managing animal shelters, rescues, veterinary treatment, and adoption processes. It is built using Oracle Database and Java (JDBC + Swing).

## Tech Stack
- Database: Oracle XE
- Backend: Java (JDBC)
- UI: Java Swing
- Build: Batch script (Windows)
- Version Control: Git

## Features
- CRUD operations for all entities
- Animal rescue and adoption tracking
- Shelter management
- Veterinary treatment and vaccination records
- Staff management (Doctors, Adopters, Admins)
- Console and GUI interfaces

## Database Schema
PERSON(personID, firstName, lastName, phone)
DOCTOR(doctorID, specialization, experience, licenseNo)
ADOPTER(adopterID, address, city, email)
ADMIN(adminID, role)
SHELTER(shelterID, name, location, capacity)
ANIMAL(animalID, name, species, breed, healthStatus, adoptionStatus, shelterID)
TREATMENT(treatmentID, animalID, doctorID, diagnosis, treatmentDate)
MEDICINE(treatmentID, medicineName, dosage)
VACCINATION(vaccinationID, animalID, vaccineName, dateGiven)
ADOPTION(adoptionID, animalID, adopterID, adminID, adoptionDate)
REPORT(reportID, animalID, reportDate, notes)


## Project Structure
ARAMS/  
├── src/  
│ ├── console/  
│ ├── gui/  
│ ├── db/  
│ └── models/  
├── lib/  
│ └── ojdbc11.jar  
├── sql/  
│ ├── create_tables.sql  
│ └── insert_data.sql  
├── screenshots/  
├── run.bat  
└── README.md  


## Setup

### 1. Create DB User
CREATE USER arams IDENTIFIED BY arams123;
GRANT CONNECT, RESOURCE TO arams;
ALTER USER arams QUOTA UNLIMITED ON USERS;

### 2. Run SQL files
create_tables.sql
insert_data.sql

### 3. Configure Connection
jdbc:oracle:thin:@localhost:1521/XEPDB1
username: arams
password: arams123

### 4. Add JDBC Driver
Place ojdbc11.jar in lib/ folder
Using batch file: run.bat

### Team
Hayyan Khan
Summaiyah Ahmed
Rameesha Fatima
