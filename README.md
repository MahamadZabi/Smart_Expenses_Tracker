# 💰 Smart Expenses Tracker

## 📌 Project Overview
Smart Expenses Tracker is a Java-based console application designed to help users manage and monitor their daily expenses efficiently. The system allows users to record expenses, categorize transactions, and generate reports to analyze spending habits.

This project demonstrates the implementation of **Java programming, JDBC connectivity, and MySQL database integration** for building a simple personal finance management system.

---

## 🎯 Objective
The main objective of this project is to develop a simple system for tracking personal expenses. It allows users to store, view, and analyze expense records in an organized manner.

---

## ⚙️ Features
- ➕ **Add Expense**  
  Add a new expense with title, category, amount, and date.

- 📋 **View All Expenses**  
  Display all recorded expenses from the database.

- 📊 **Category-wise Report**  
  View total expenses grouped by category.

- 📅 **Monthly Report**  
  Generate reports for monthly expenses.

- 🗄 **Database Storage**  
  Uses MySQL database to store all expense records.

---

## 🛠 Technologies Used

| Technology | Purpose |
|-----------|--------|
| Java | Core programming language |
| JDBC | Database connectivity |
| MySQL | Data storage |
| SQL | Database queries |
| Eclipse / IntelliJ | Development IDE |

---

## 🏗 Project Structure

```
Smart_Expenses_Tracker
│
├── MainApp.java        # Application entry point
├── Expense.java        # Expense model class
├── ExpenseDAO.java     # Database operations (DAO)
└── Database (MySQL)    # Stores expense records
```

---

## 🗄 Database Setup

Create the database:

```sql
CREATE DATABASE expense_db;
```

Create the table:

```sql
CREATE TABLE expenses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    category VARCHAR(50),
    amount DOUBLE,
    date DATE
);
```

---

## 🚀 How to Run the Project

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/MahamadZabi/Smart_Expenses_Tracker.git
```

### 2️⃣ Open the Project
Open the project in **Eclipse / IntelliJ IDEA**.

### 3️⃣ Configure Database
Update the database credentials in the Java file:

```java
Connection con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/expense_db",
    "root",
    "your_password"
);
```

### 4️⃣ Run the Application
Run the **MainApp.java** file to start the program.

---

## 📊 Example Workflow
1. Start the application  
2. Add a new expense  
3. Store the expense in the database  
4. View all expenses  
5. Generate category-wise or monthly reports  

---

## 📚 Learning Outcomes
Through this project, the following concepts were implemented and practiced:

- JDBC connectivity with MySQL
- CRUD operations using Java
- SQL queries within Java applications
- DAO (Data Access Object) pattern
- Console-based application development

---

## 🔮 Future Improvements
- Web version using **Servlets and JSP**
- User login and authentication
- Graphical expense reports
- Export reports to **PDF/Excel**
- Mobile or web application interface

---

## 🤝 Contribution
Contributions are welcome.  
If you would like to improve this project, feel free to fork the repository and submit a pull request.

---

## 📜 License
This project is open-source and available under the **MIT License**.

---
