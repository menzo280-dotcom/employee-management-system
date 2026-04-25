# 💼 Employee Management System (Java CLI)

## 📌 Overview

This project is a **Command-Line Employee Management System** developed in Java.
It allows basic management of employees using a simple interactive menu.

The system was built to practice **Object-Oriented Programming (OOP)**, collections, and structured logic.

---

## 🚀 Features

* ✅ Register new employees
* 📋 List all employees
* 🔍 Search employee by ID
* 💰 Increase employee salary
* ❌ Input validation (invalid values handling)

---

## 🛠 Technologies Used

* Java
* Collections (`List`, `ArrayList`)
* Scanner (user input)

---

## 🧠 Concepts Applied

* Object-Oriented Programming (OOP)
* Encapsulation
* Data handling with lists
* Method decomposition
* Input validation

---

## ▶️ How to Run

1. Clone the repository:

```bash
git clone https://github.com/menzo280-dotcom/employee-management-system.git
```

2. Open in your IDE (Eclipse, IntelliJ, VS Code)

3. Run the file:

```text
Program.java
```

---

## 📋 System Menu

```
=== Employee System ===
1 - Register employee
2 - List employees
3 - Search by ID
4 - Increase salary
5 - Exit
```

---

## 🧪 Example Usage

### ➕ Register Employee

```
Option: 1
Enter employee ID: 1
Enter name: João
Enter salary: 2000

✅ Employee registered successfully!
```

---

### 📋 List Employees

```
Option: 2

--- Employee List ---
ID: 1 | Name: João | Salary: 2000.00
```

---

### 🔍 Search Employee

```
Option: 3
Enter employee ID: 1

✅ Employee found:
ID: 1 | Name: João | Salary: 2000.00
```

---

### 💰 Increase Salary

```
Option: 4
Enter employee ID: 1
Enter percentage: 10

✅ Salary updated:
ID: 1 | Name: João | Salary: 2200.00
```

---

## ⚠️ Error Handling

* ❌ Invalid input (letters instead of numbers)
* ❌ Employee not found
* ❌ Duplicate ID
* ❌ Empty name
* ❌ Invalid salary

---

## 📁 Project Structure

```
src/
 ├── application/
 │     Program.java
 └── entities/
       Employee.java
```

---

## 📈 Future Improvements

* 💾 Save data to file (persistence)
* 🧩 Separate service layer
* 🗑 Add employee removal feature
* 🌐 Create a web version (Spring Boot)

---

## 👨‍💻 Author

**Enzo Martins**

---

## ⭐ About

This project is part of my journey learning Java and backend development.
I’m continuously improving my skills by building practical projects.

Feel free to explore and give feedback!
