import java.util.ArrayList;
import java.util.Scanner;


public class StudentManagementSystemMain {
    public static void main(String[] args) {
        StudentManager studentManager = new StudentManager();
        CourseManager courseManager = new CourseManager();
        EnrollmentManager enrollmentManager = new EnrollmentManager();
        Scanner scanner = new Scanner(System.in);
        SampleData(studentManager, courseManager, enrollmentManager);
    //menu loop
    while (true) {
        System.out.println("Student Management System");
        System.out.println("1. Add Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Find Student");
        System.out.println("4. List All Students");
        System.out.println("5. Add Course");
        System.out.println("6. Enroll Student in Course");
        System.out.println("7. Assign Grade");
        System.out.println("8. Calculate Student GPA");
        System.out.println("9. Generate Reports");
        System.out.println("0. Exit");  
        System.out.print("Select 0-9: ");

        int choice = scanner.nextInt();

        //options and call the methods

        if (choice == 0) {
            System.out.println("Exiting");
            break;
        }else if (choice == 1){
            addStudent(studentManager, scanner);
        }else if (choice == 2){
            removeStudent(studentManager, scanner);
        }else if (choice == 3){
            findStudent(studentManager, scanner);
        }else if (choice == 4){
            listAllStudents(studentManager);
        }else if (choice == 5){
            addCourse(courseManager, scanner);
        }else if (choice == 6){
            enrollStudent(enrollmentManager, studentManager, courseManager, scanner);
        }else if (choice == 7){
            assignGrade(enrollmentManager, studentManager, courseManager, scanner);
        }else if (choice == 8){
            calculateGPA(enrollmentManager, studentManager, courseManager, scanner);
        }else if (choice == 9){
            generateReports(enrollmentManager, studentManager, courseManager, scanner);
        }else {
            System.out.println("Invalid choice. Please select 0-9.");
        }
    }
    scanner.close();
}
    public static void SampleData(StudentManager studentManager, CourseManager courseManager, EnrollmentManager enrollmentManager) {
        // Add some students
    studentManager.addStudent(new Student("S001", "Alice", "Smith", "alice@university.edu", 3.8, "Computer Science", 2));
    studentManager.addStudent(new Student("S002", "Bob", "Jones", "bob@university.edu", 3.5, "Mathematics", 3));
    studentManager.addStudent(new Student("S003", "Charlie", "Brown", "charlie@university.edu", 3.9, "Computer Science", 2));
    studentManager.addStudent(new Student("S004", "Chelsea", "T", "chelsea@university.edu", 3.4, "Nursing", 3));
    studentManager.addStudent(new Student("S005", "David", "M", "davidi@university.edu",2.3, "History", 2));
    studentManager.addStudent(new Student("S006", "Emily", "R", "emily@university.edu", 1.2, "Psychology", 1));
    studentManager.addStudent(new Student("S007", "Frank", "S", "frank@university.edu", 3.0, "Engineering", 2));
    studentManager.addStudent(new Student("S008", "Grace", "L", "grace@gmail.com", 2.3, "Business", 3));
    studentManager.addStudent(new Student("S009", "Hannah", "W", "hannah@gmail.com", 3.6, "Biology", 2));
    studentManager.addStudent(new Student("S010", "Ian", "K", "ian@university.com", 2.8, "Chemistry", 1));
    studentManager.addStudent(new Student("S011", "Pat", "Smith", "patS@gmail.com", 3.2, "Computer Science", 2));


    // Add  courses 
    courseManager.addCourse(new Course("CISC3130", "Data Structures", 3, "Dr. Smith", 30, new ArrayList<>()));
    courseManager.addCourse(new Course("MATH101", "Calculus I", 4, "Dr. Johnson", 23, new ArrayList<>()));
    courseManager.addCourse(new Course("HIST201", "World History", 3, "Dr. Lee", 20, new ArrayList<>()));
    courseManager.addCourse(new Course("PSYC101", "Introduction to Psychology", 3, "Dr. Brown", 30, new ArrayList<>()));
    courseManager.addCourse(new Course("ENGR202", "Thermodynamics", 4, "Dr. Davis", 25, new ArrayList<>()));

    //enrollments

    enrollmentManager.enrollStudent("S001", "CISC3130", "Fall" );
    enrollmentManager.enrollStudent("S002", "MATH101", "Spring" );
    enrollmentManager.enrollStudent("S003", "CISC3130", "Fall" );
    enrollmentManager.enrollStudent("S004", "PSYC101", "Spring" );  
    enrollmentManager.enrollStudent("S005", "HIST201", "Fall" );
    enrollmentManager.enrollStudent("S006", "PSYC101", "Spring" );

    //grades
    enrollmentManager.assignGrade("E001", "A");
    enrollmentManager.assignGrade("E002", "C");
    enrollmentManager.assignGrade("E003", "D");
    enrollmentManager.assignGrade("E004", "B");
    enrollmentManager.assignGrade("E005", "C");
    enrollmentManager.assignGrade("E006", "B");   
    
    System.out.println("Generics Demo");

    //find student with highest GPA
    ArrayList<Student> allStudents = studentManager.getHonorStudents(0);
    Student topStudent = ArrayListUtils.findMax(allStudents);
    System.out.println("Top Student: " + topStudent.getFullName() + "GPA: " + topStudent.getGpa());
    
    //filter students with GPa above 3.5
    ArrayList<Student> highGpa = new ArrayList<>();
    for (int i =0; i < allStudents.size(); i++) {
        if (allStudents.get(i).getGpa() >= 3.5) {
            highGpa.add(allStudents.get(i));
        }
    }
    System.out.println("Students with 3.5 and up GPA: " + highGpa.size());

    Pair<String, Double> topPair = new Pair<> (topStudent.getStudentId(), topStudent.getGpa());
    System.out.println("Top Pair: " + topPair);
// remove and push to top
    GenericStack <String> stack = new GenericStack<>();
    stack.push("E005");
    stack.push("E006");
    System.out.println(" Stack pop: " + stack.pop());

    //stores course code
    GenericList<String> courseList = new GenericList<>();
    courseList.add("E007");
    courseList.add("E010");
    System.out.println("GenericList Size: " + courseList.size());

    }
    //add student
    private static void addStudent(StudentManager studentManager, Scanner scanner) {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.next();
        System.out.print("Enter First Name: ");
        String firstName = scanner.next();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.next();
        System.out.print("Enter Email: ");
        String email = scanner.next();
        System.out.print("Enter GPA: ");
        double gpa = scanner.nextDouble();
        System.out.print("Enter Major: ");
        String major = scanner.next();
        System.out.print("Enter Year: ");
        int year = scanner.nextInt();
        Student student = new Student(studentId, firstName, lastName, email, gpa, major, year);
        studentManager.addStudent(student);
    }

    //remove student
    private static void removeStudent(StudentManager studentManager, Scanner scanner) {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.next();
        if (studentManager.removeStudent(studentId)) {
            System.out.println("Student removed.");
        } else {
            System.out.println("Student not found.");
        }
    }

    //find student 
    private static void findStudent(StudentManager studentManager, Scanner scanner) {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.next();
        Student student = studentManager.findStudent(studentId);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }

    //list all students 
    private static void listAllStudents(StudentManager studentManager) {
        System.out.println("All Students: ");
        studentManager.printAllStudents();
    }

    //add course
    private static void addCourse(CourseManager courseManager, Scanner scanner) {
        System.out.print("Course Code: ");
        String courseCode = scanner.next();
        System.out.print("Course Name: ");
        String courseName = scanner.next();
        System.out.print("Credits: ");
        int credits = scanner.nextInt();
        System.out.print("Instructor: ");
        String instructor = scanner.next();
        System.out.print("Max Enrollment: ");
        int maxEnrollment = scanner.nextInt();

        Course course = new Course(courseCode, courseName, credits, instructor, maxEnrollment, new ArrayList<>());
        courseManager.addCourse(course);
    }

    //enroll student in course
    private static void enrollStudent(EnrollmentManager enrollmentManager, StudentManager studentManager, CourseManager courseManager, Scanner scanner) {
        System.out.print("Student ID: ");
        String studentId = scanner.next();

        //check if student exist
        if (studentManager.findStudent(studentId) == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Course Code: ");
        String courseCode = scanner.next(); 

        //check if course exist
        if (courseManager.findCourse(courseCode) == null) {
            System.out.println("Course not found.");
            return;
        }
        System.out.print("Semester: ");
        String semester = scanner.next();
        enrollmentManager.enrollStudent(studentId, courseCode, semester);
        System.out.println("Student enrolled.");
    }

    //assign grades
    private static void assignGrade(EnrollmentManager enrollmentManager, StudentManager studentManager, CourseManager courseManager, Scanner scanner) {
        System.out.print("Enrollment ID: ");
        String enrollmentId = scanner.next();

        //check if id exist
        if (enrollmentManager.findEnrollment(enrollmentId) == null) {
            System.out.println("Enrollment not found.");
            return;
        }

        System.out.print("Grade: ");
        String grade = scanner.next().toUpperCase();

        //check if valid grade
        if (!grade.matches("[ABCDF]")) {
            System.out.println("Invalid. Enter A, B, C, D, or F.");
            return;
        }
        enrollmentManager.assignGrade(enrollmentId, grade);
        System.out.println("Grade assigned.");
    }

    //calculate GPA
    private static void calculateGPA(EnrollmentManager enrollmentManager, StudentManager studentManager, CourseManager courseManager, Scanner scanner) {
        System.out.print("Student ID: ");
        String studentId = scanner.next();

        //check if student exist
        if (studentManager.findStudent(studentId) == null) {
            System.out.println("Student not found.");
            return;
        }

        double gpa = enrollmentManager.calculateStudentGpa(studentId);
        Student student = studentManager.findStudent(studentId);        
        System.out.printf("GPA for Student %s: %.2f%n", student.getFullName(), gpa);
    }

    //get report
    private static void generateReports(EnrollmentManager enrollmentManager, StudentManager studentManager, CourseManager courseManager, Scanner scanner) {
        ReportGenerator report = new ReportGenerator();
        System.out.println("Report");
        System.out.println("1. Student Report");
        System.out.println("2. Course Report");
        System.out.println("3. Major Report");
        System.out.println("4. Honor Roll Report ");
        System.out.println("Select 1-4: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter Student ID: ");
            String studentId = scanner.next();
            report.generateStudentReport(studentId, studentManager, enrollmentManager);
        } else if (choice == 2) {
            System.out.print("Enter Course Code: ");
            String courseCode = scanner.next();
            report.generateCourseReport(courseCode, courseManager, enrollmentManager);
        } else if (choice == 3) {
            System.out.print("Enter Major: ");
            String major = scanner.next();
            report.generateMajorReport(major, studentManager);
        } else if (choice == 4) {
            report.generateHonorRollReport(studentManager, 3.5);
        } else {
            System.out.println("Invalid choice. Please select 1-4.");
        }
    }






}
