🕵️ Criminal Record Management System

Hi! 👋 I’m Abhay, and this is my Criminal Record Management System built in Java with JDBC & MySQL.
I created it as a CLI (Command Line Interface) project to practice Java OOP, database connectivity, and CRUD operations.

📌 Features

➕ Add Criminal – Enter criminal details (name, age, gender, crime, arrest date, etc.)

📋 View All Criminals – Fetch & display all criminal records from the database

🔍 Search Criminal – Search by ID or Name

✏️ Update Criminal – Modify details of an existing record

❌ Delete Criminal – Remove a record securely

📊 Sort Criminals – Sort by age, crime type, or arrest date

Basically, it’s a mini-DBMS project that works like a record management system for law enforcement.

🛠 Tech Stack

Java (JDBC) – Core application logic

MySQL – Database for storing criminal records

OOP Concepts – Encapsulation, abstraction, modular design

CLI (Scanner class) – For user input

💡 How it Works

The user runs the program from the terminal.

A menu-driven system appears with options (Add, View, Search, Update, Delete, Sort).

All data is stored/retrieved from a MySQL database using JDBC.

Records are updated dynamically based on user input.



🚀 How to Run Locally
1️⃣ Clone the repo
git clone https://github.com/abhaysingh200/Criminal-Record-Management.git

2️⃣ Create MySQL Database
CREATE DATABASE criminal_db;
USE criminal_db;

CREATE TABLE criminals (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    gender VARCHAR(10),
    crimeType VARCHAR(100),
    crimeDescription TEXT,
    arrestDate DATE,
    prisonTerm INT
);

3️⃣ Configure Database in Code

Update your CriminalDAO.java with your MySQL credentials:

String url = "jdbc:mysql://localhost:3306/criminal_db";
String user = "root";
String password = "your_password";

4️⃣ Compile & Run the Project
javac MainApp.java
java MainApp
