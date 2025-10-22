import java.util.*;

class Course {
    String courseID;
    String courseName;
    String instructor;
    int maxSeats;
    int enrolledCount = 0;
    String schedule;

    public Course(String courseID, String courseName, String instructor, int maxSeats, String schedule) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.instructor = instructor;
        this.maxSeats = maxSeats;
        this.schedule = schedule;
    }

    public boolean isSeatAvailable() {
        return enrolledCount < maxSeats;
    }
}

class Student {
    String rollNumber;
    String name;
    ArrayList<Course> enrolledCourses = new ArrayList<>();

    public Student(String rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    public void enroll(Course course) {
        enrolledCourses.add(course);
        course.enrolledCount++;
    }

    public void drop(Course course) {
        enrolledCourses.remove(course);
        course.enrolledCount--;
    }

    public void viewSchedule() {
        if (enrolledCourses.isEmpty()) {
            System.out.println("No courses enrolled.");
            return;
        }
        System.out.println("Your Course Schedule:");
        for (Course c : enrolledCourses) {
            System.out.println(c.courseID + " - " + c.courseName + " (" + c.schedule + ")");
        }
    }
}

class Admin {
    private final String username = "admin";
    private final String password = "1234";

    public boolean login(String user, String pass) {
        return user.equals(username) && pass.equals(password);
    }
}

public class project {
    static ArrayList<Course> courses = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        addDummyCourses();  

        while (true) {
            System.out.println("\n=== College Course Registration System ===");
            System.out.println("1. Login");
            System.out.println("2. Register as New Student");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> login();
                case 2 -> registerStudent();
                case 3 -> {
                    System.out.println("Thank you! Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void login() {
        System.out.print("Enter Username: ");
        String user = sc.nextLine();
        System.out.print("Enter Password (Admin) or Roll Number (Student): ");
        String pass = sc.nextLine();

        Admin admin = new Admin();
        if (admin.login(user, pass)) {
            adminMenu();
        } else {
            studentMenu(user, pass); 
        }
    }

    static void registerStudent() {
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty.");
            return;
        }

        System.out.print("Enter Your Roll Number: ");
        String roll = sc.nextLine().trim();
        if (roll.isEmpty()) {
            System.out.println("Error: Roll Number cannot be empty.");
            return;
        }

        for (Student s : students) {
            if (s.rollNumber.equals(roll)) {
                System.out.println("A student with this roll number already exists.");
                return;
            }
        }

        Student student = new Student(roll, name);
        students.add(student);
        System.out.println("Registration successful! You can now log in using your roll number.");
    }

    static void studentMenu(String name, String rollNumber) {
        Student currentStudent = null;
        for (Student s : students) {
            if (s.rollNumber.equals(rollNumber)) {
                currentStudent = s;
                break;
            }
        }

        if (currentStudent == null) {
            System.out.println("Student not found. Please register first.");
            return;
        } else {
            System.out.println("Welcome back, " + currentStudent.name + "!");
        }

        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Register for Course");
            System.out.println("2. Drop Course");
            System.out.println("3. View Enrolled Courses");
            System.out.println("4. View My Schedule");
            System.out.println("5. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> registerCourse(currentStudent);
                case 2 -> dropCourse(currentStudent);
                case 3 -> viewCourses();
                case 4 -> currentStudent.viewSchedule();
                case 5 -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid input.");
            }
        }
    }

    static void registerCourse(Student student) {
        viewCourses();
        System.out.print("Enter Course ID to enroll: ");
        String cid = sc.nextLine();

        for (Course c : courses) {
            if (c.courseID.equals(cid)) {
                if (student.enrolledCourses.contains(c)) {
                    System.out.println("Already enrolled.");
                    return;
                }
                if (c.isSeatAvailable()) {
                    student.enroll(c);
                    System.out.println("Enrolled successfully.");
                } else {
                    System.out.println("Course is full.");
                }
                return;
            }
        }
        System.out.println("Course not found.");
    }

    static void dropCourse(Student student) {
        student.viewSchedule();
        System.out.print("Enter Course ID to drop: ");
        String cid = sc.nextLine();

        for (Course c : student.enrolledCourses) {
            if (c.courseID.equals(cid)) {
                student.drop(c);
                System.out.println("Dropped successfully.");
                return;
            }
        }
        System.out.println("You are not enrolled in this course.");
    }

    static void viewCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\nAvailable Courses:");
        for (Course c : courses) {
            System.out.println(c.courseID + " - " + c.courseName +
                    " | Instructor: " + c.instructor +
                    " | Seats: " + c.enrolledCount + "/" + c.maxSeats +
                    " | Schedule: " + c.schedule);
        }
    }

    static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. Add Course");
            System.out.println("2. Delete Course");
            System.out.println("3. View All Courses");
            System.out.println("4. Logout");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> addCourse();
                case 2 -> deleteCourse();
                case 3 -> viewCourses();
                case 4 -> {
                    System.out.println("Admin logged out.");
                    return;
                }
                default -> System.out.println("Invalid input.");
            }
        }
    }

    static void addCourse() {
        System.out.print("Enter Course ID: ");
        String cid = sc.nextLine();
        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Instructor: ");
        String inst = sc.nextLine();
        System.out.print("Enter Max Seats: ");
        int seats = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Schedule (e.g., Mon 9-11): ");
        String sched = sc.nextLine();

        Course course = new Course(cid, name, inst, seats, sched);
        courses.add(course);
        System.out.println("Course added.");
    }

    static void deleteCourse() {
        System.out.print("Enter Course ID to delete: ");
        String cid = sc.nextLine();
        Course toRemove = null;
        for (Course c : courses) {
            if (c.courseID.equals(cid)) {
                toRemove = c;
                break;
            }
        }
        if (toRemove != null) {
            courses.remove(toRemove);
            System.out.println("Course removed.");
        } else {
            System.out.println("Course not found.");
        }
    }

    static void addDummyCourses() {
        courses.add(new Course("CS101", "Java", "Mr. S", 30, "Mon 9-11"));
        courses.add(new Course("DSA201", "DSA", "Mr. J", 25, "Tue 10-12"));
        courses.add(new Course("IOT110", "IOT", "Mr. L", 20, "Wed 2-4"));
        courses.add(new Course("LIN102", "Linux", "Ms. G", 15, "Thu 11-1"));
        courses.add(new Course("OOSE101", "OOSE", "Mr. A", 20, "Fri 10-12"));
    }
}
