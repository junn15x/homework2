import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

    //Part 1 TEST
    StudentManager manager = new StudentManager();
    manager.addStudent(new Student("S001", "Alice", "Smith", "alice@university.edu", 3.8, "Computer Science", 2));
    manager.addStudent(new Student("S002", "Bob", "Jones", "bob@university.edu", 3.5, "Mathematics", 3));
    manager.addStudent(new Student("S003", "Charlie", "Brown", "charlie@university.edu", 3.9, "Computer Science", 2));
    manager.printAllStudents();
    System.out.println("Average GPA: " + manager.getAverageGpa());
    System.out.println("CS Students: " + manager.getStudentsByMajor("Computer Science").size());

    //Part 2 TEST

    CourseManager courseManager = new CourseManager();
    courseManager.addCourse(new Course("CISC3130", "Data Structures", 3, "Dr. Smith", 30, new ArrayList<>()));
    courseManager.addCourse(new Course("MATH101", "Calculus I", 4, "Dr. Johnson", 25, new ArrayList<>()));

    EnrollmentManager enrollmentManager = new EnrollmentManager();
    enrollmentManager.enrollStudent("S001", "CISC3130", "Fall 2024");
    enrollmentManager.assignGrade("E001", "A");
    System.out.println("Student GPA: " + enrollmentManager.calculateStudentGpa("S001"));

    //Part 4.2

    GenericList<String> strings = new GenericList<>();
    strings.add("Hello");

    GenericList<Integer> numbers = new GenericList<>();
    numbers.add(42);

    GenericList<Student> students = new GenericList<>();
    students.add(new Student("S011", "Pat", "Smith", "pat@university.com", 3.2, "Computer Science", 2));


    //Part 4.3
    ArrayList<Integer> ints = new ArrayList<>();
    ints.add(10);
    ints.add(20);
    ints.add(30);
    System.out.println("Sum: " + ArrayListUtils.sum(ints));
    System.out.println("Average: " + ArrayListUtils.average(ints));

    //Part 4.4
    ArrayList<Integer> randomInts = new ArrayList<>();
    randomInts.add(5);
    randomInts.add(15);
    randomInts.add(25);
    System.out.println("sumNumbers: " + ArrayListUtils.sumNumbers(randomInts));

    ArrayList<Number> numList = new ArrayList<>();
    ArrayListUtils.addNumbers(numList);
    System.out.println("numList: " + numList);

    ArrayListUtils.printList(randomInts);


    //Part 5.1
    GenericStack<String> stack = new GenericStack<>();
    stack.push("First");
    stack.push("Second");
    System.out.println(stack.pop());  // Second

    //Part 5.2
    GenericQueue<Integer> queue = new GenericQueue<>();
    queue.enqueue(10);
    queue.enqueue(20);
    System.out.println(queue.dequeue());  // 10
    }

}
