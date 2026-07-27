# Smart Interview Preparation Portal

## Project Overview

Smart Interview Preparation Portal is a console-based Java application developed using JDBC and MySQL. The application helps students prepare for technical interviews by taking quizzes in Java, SQL, and Aptitude. It provides separate Admin and Student modules, quiz result tracking, automatic score calculation, percentage calculation, badge generation, and previous quiz history.

---

## Features

### Admin Module
- Admin Login
- Add Interview Questions
- View Questions
- Update Questions
- Delete Questions
- Manage Question Database

### Student Module
- Student Login
- Start Quiz
- Select Quiz Category (Java, SQL, Aptitude)
- Automatic Score Calculation
- Percentage Calculation
- Badge Generation
- Save Quiz Results
- View Previous Quiz Results

---

## Technology Stack

### Programming Language
- Java

### Database
- MySQL

### Database Connectivity
- JDBC (Java Database Connectivity)

### IDE
- Visual Studio Code (VS Code)

### Version Control
- Git
- GitHub

---

## Database Tables

- users
- questions
- quiz_results
- badges

---

## Project Structure

```
SmartInterviewPreparationPortal
│
├── src
│   └── com.smartinterview
│       ├── config
│       │   └── DBConnection.java
│       │
│       ├── dao
│       │   ├── UserDAO.java
│       │   ├── QuestionDAO.java
│       │   ├── QuizResultDAO.java
│       │   └── BadgeDAO.java
│       │
│       ├── model
│       │   ├── User.java
│       │   ├── Question.java
│       │   └── QuizResult.java
│       │
│       ├── service
│       │   └── QuizService.java
│       │
│       └── ui
│           ├── Main.java
│           └── Test Classes
│
└── README.md
```

---

## Application Workflow

1. User opens the application.
2. User logs in as Admin or Student.
3. Admin manages interview questions.
4. Student selects a quiz category.
5. Questions are displayed one by one.
6. Student answers all questions.
7. Score and percentage are calculated automatically.
8. Badge is awarded based on performance.
9. Quiz results are stored in the MySQL database.
10. Students can view their previous quiz history.

---

## Badge Criteria

| Percentage | Badge |
|------------|----------------|
| 90% - 100% | Master |
| 75% - 89% | Expert |
| 50% - 74% | Intermediate |
| Below 50% | Beginner |

---

## Sample Output

### Student Login

```
Login Successful!
Welcome Ravi
```

### Quiz Result

```
Quiz Completed!
Your Score : 5 / 5
Percentage : 100.0%
Badge Earned : Java Master
Quiz Result Saved Successfully!
```

---

## Key Concepts Used

- Object-Oriented Programming (OOP)
- JDBC
- CRUD Operations
- MySQL Database
- Java Collections
- Exception Handling
- Layered Architecture
- Role-Based Login System
- Console-Based User Interface

---

## Future Enhancements

- Spring Boot Integration
- HTML, CSS and JavaScript Frontend
- Bootstrap Responsive UI
- Student Registration Page
- Admin Dashboard
- Password Encryption
- Random Question Generation
- Quiz Timer
- Leaderboard
- Performance Analytics
- Email Notifications

---

## How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/slawvanya510-boop/smartInterviewPreparationPortal.git
```

### 2. Open the Project

Open the project using Visual Studio Code.

### 3. Configure Database

Create the required MySQL database and tables.

Update the database credentials in:

```
DBConnection.java
```

### 4. Run the Application

Run:

```
Main.java
```

---

## Learning Outcomes

This project demonstrates practical knowledge of:

- Java Programming
- JDBC
- MySQL
- CRUD Operations
- Role-Based Authentication
- Database Connectivity
- Console Application Development
- Git & GitHub Version Control

---

## Author

**S. Lawvanya**

GitHub:
https://github.com/slawvanya510-boop

---

## Project Status

**Completed**

This project is the Phase 1 Console Application of the Smart Interview Preparation Portal developed using Java, JDBC, and MySQL.

The next phase of the project will be upgraded into a full-stack web application using Spring Boot, HTML, CSS, JavaScript, Bootstrap, and MySQL.