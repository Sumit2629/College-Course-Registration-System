# 🎓 College Course Registration System (Java Console Application)

A **Java-based console application** that simulates a **College Course Registration System**.  
It allows **students** to register, enroll/drop courses, and view their schedules — while **admins** can manage courses.

---

## 🧭 Table of Contents
- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [How to Run](#-how-to-run)
- [Example Output](#-example-output)
- [Preloaded Dummy Courses](#-preloaded-dummy-courses)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)
- [License](#-license)

---

## 🚀 Features

### 👨‍🎓 Student Features
- Register as a new student with name and roll number  
- Login using roll number  
- View all available courses  
- Enroll in available courses (if seats are open)  
- Drop enrolled courses  
- View all enrolled courses  
- View personal class schedule  

### 🧑‍💼 Admin Features
- Secure login (Username: `admin`, Password: `1234`)  
- Add new courses  
- Delete existing courses  
- View all available courses  

---

## 💻 Tech Stack
| Component | Technology Used |
|------------|-----------------|
| Programming Language | Java (JDK 8 or higher) |
| Libraries | java.util.*, java.lang.* |
| Platform | Console-based Application |
| IDE (optional) | IntelliJ IDEA / Eclipse / VS Code |

---

## 🧩 Project Structure

| Class Name | Description |
|-------------|--------------|
| **Course** | Stores details like ID, name, instructor, max seats, enrolled count, and schedule. |
| **Student** | Represents a student with roll number, name, and enrolled courses. |
| **Admin** | Handles admin authentication and admin-only operations. |
| **project (main)** | Contains the main logic, menus, and data management. |

```
📦 CollegeCourseRegistrationSystem
 ┣ 📜 project.java
 ┗ 📜 README.md
```

---

## ⚙️ How to Run

### 🧠 Prerequisites
- Install **Java JDK 8+**
- Set up environment variables (`JAVA_HOME`, `PATH`)
- Use any terminal or IDE that supports Java

### 🏃 Steps to Execute
1. Clone or download this repository.
2. Open the folder in your IDE or terminal.
3. Compile the Java file:
   ```bash
   javac project.java
   ```
4. Run the compiled class:
   ```bash
   java project
   ```

---

## 🧮 Example Output

### **Main Menu**
```
=== College Course Registration System ===
1. Login
2. Register as New Student
3. Exit
Enter choice:
```

### **Admin Login**
```
Enter Username: admin
Enter Password (Admin) or Roll Number (Student): 1234

--- Admin Menu ---
1. Add Course
2. Delete Course
3. View All Courses
4. Logout
```

### **Student Registration**
```
Enter Your Name: John Doe
Enter Your Roll Number: 23CS101
Registration successful! You can now log in using your roll number.
```

### **Student Menu**
```
--- Student Menu ---
1. Register for Course
2. Drop Course
3. View Enrolled Courses
4. View My Schedule
5. Logout
```

---

## 📘 Preloaded Dummy Courses

| Course ID | Course Name | Instructor | Max Seats | Schedule |
|------------|-------------|-------------|------------|-----------|
| CS101 | Java | Mr. S | 30 | Mon 9-11 |
| DSA201 | DSA | Mr. J | 25 | Tue 10-12 |
| IOT110 | IOT | Mr. L | 20 | Wed 2-4 |
| LIN102 | Linux | Ms. G | 15 | Thu 11-1 |
| OOSE101 | OOSE | Mr. A | 20 | Fri 10-12 |

---

## 🧰 Future Enhancements

- [ ] Store student and course data persistently (File or Database)  
- [ ] Add password authentication for students  
- [ ] Prevent time conflicts between course schedules  
- [ ] Display enrolled student list for each course (admin view)  
- [ ] GUI version using **JavaFX** or **Swing**  
- [ ] Generate report of student enrollments  

---

## 🧑‍🏫 Author

**👤 Sumit Arora**  
📧 Email: *sumitmakkar05@gmail.com*  
💼 GitHub: [github.com/yourusername](https://github.com/Sumit2629)  

---

## 📄 License

This project is licensed under the **MIT License**.  
You are free to use, modify, and distribute this software with attribution.

```
MIT License © 2025 Sumit Arora
```

---

## 🌟 Acknowledgements

- Java Documentation: [https://docs.oracle.com/javase/8/docs/api/](https://docs.oracle.com/javase/8/docs/api/)
- Inspired by real-world university registration systems.


