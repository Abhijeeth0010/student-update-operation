# 📘 Student Update Operation (Hibernate)

A simple **Java + Hibernate (JPA)** project that demonstrates the **Update** operation on a **Student** entity in a database.

This repository focuses on showing how to **fetch an existing student record, modify its fields, and save those changes back to the database** using Hibernate ORM. Hibernate simplifies database interactions by mapping Java objects to relational database tables without writing raw SQL.:contentReference[oaicite:0]{index=0}

---

## 🧠 Purpose

This project shows how to:

- Connect a Java application to a database using Hibernate JPA
- Fetch an existing `Student` object from the database
- Update one or more fields (e.g., name, age, course)
- Save the updated object so that changes persist in the database

This is an essential part of CRUD (Create, Read, Update, Delete) operations in real-world applications.:contentReference[oaicite:1]{index=1}

---

## 🛠️ Technologies Used

| Category | Tools / Libraries |
|----------|------------------|
| **Language** | Java |
| **ORM** | Hibernate (JPA implementation) |
| **Database** | MySQL / other SQL DB |
| **Build Tool** | Maven |

---
💻 How It Works

Configure Hibernate:
Hibernate connects to the database using settings in hibernate.cfg.xml.

Open a Session:
Use Hibernate’s SessionFactory to open a session.

Fetch the Student:
Retrieve a student object by its primary key (e.g., ID) using session.get(Student.class, id).

Modify Fields:
Change one or more student attributes like name, age, or course.

Save Update:
Use session.update() or session.saveOrUpdate() to persist the changes.

🚀 Setup & Run
📌 Prerequisites

Make sure your system has:

JDK 11+

Maven

A running relational database (like MySQL) with student table

🏃 Run Locally

Clone the repository

git clone https://github.com/Abhijeeth0010/student-update-operation.git
cd student-update-operation

Update Database Connection

Open:

src/main/resources/hibernate.cfg.xml

And set your:

Database URL

Username

Password

Dialect (e.g., MySQL, PostgreSQL)

Build & Run

mvn clean install
mvn exec:java

The program will perform the update operation on a selected student record.

🧪 What You’ll Learn

✨ How Hibernate helps perform update operations on persistent objects
✨ How to use Session, Transaction, and entity lifecycle APIs
✨ How ORM simplifies working with databases without writing SQL directly

For reference, Hibernate update logic typically involves fetching the object, modifying it, and then syncing those changes with the database.

📌 Tips & Next Steps

You can extend this repository by adding:

Create & Delete operations

Console or GUI input for selecting student and fields to update

REST API using Spring Boot

List view of all students before & after update
