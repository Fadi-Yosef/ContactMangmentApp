# 📱 Contact Management Application

A simple **Java console-based Contact Management System** that allows users to manage contacts efficiently.

The application supports adding, searching, updating, deleting contacts, and exporting them to a CSV file.

---

## 🚀 Features

* ➕ Add new contacts
* 🔍 Search contact by name
* 📞 Search contact by mobile number
* 📋 Display all contacts
* ✏️ Update existing contact
* ❌ Delete contacts
* 📤 Export contacts to CSV file
* ✔ Mobile number validation
* 🧪 Unit testing with JUnit

---

## 🛠 Technologies Used

* ☕ Java
* 📦 Maven
* 🧪 JUnit 5
* 💻 IntelliJ IDEA
* 🌐 Git & GitHub

---

## 📂 Project Structure

```
ContactManagementApp
│
├── src
│   ├── main
│   │   └── java
│   │       └── se.lexicon
│   │           ├── Main.java
│   │           ├── ContactDAO.java
│   │           └── Data.java
│   │
│   └── test
│       └── java
│           └── se.lexicon
│               └── ContactDAOTest.java
│
├── pom.xml
└── README.md
```

---

## ▶️ How to Run the Project

### 1️⃣ Clone the repository

```
git clone https://github.com/Fadi-Yosef/ContactManagmentApp.git
```

### 2️⃣ Open the project

Open the project using **IntelliJ IDEA**.

### 3️⃣ Run the application

Run:

```
Main.java
```

---

## 📋 Application Menu

```
=== Contact Management ===

1. Add Contact
2. Search by Name
3. Display All Contacts
4. Search by Mobile
5. Delete Contact
6. Update Contact
7. Export to CSV
0. Exit
```

---

## 🧪 Running Tests

Unit tests are located here:

```
src/test/java/se/lexicon/ContactDAOTest.java
```

Run tests by:

* Right clicking **ContactDAOTest**
* Select **Run Tests**

---

## 📱 Mobile Number Validation

Rules for valid mobile numbers:

* Must start with **07**
* Must contain **10 digits**

Example:

```
0712345678
```

---

## 📄 CSV Export Example

The application can export contacts to:

```
contacts.csv
```

Example content:

```
Name,Mobile
John,0712345678
Anna,0723456789
```

---

## 👨‍💻 Author

**Fadi Yosef**

---

## 📚 Purpose

This project was built for **learning Java, Maven, and unit testing**.

│   │
```
