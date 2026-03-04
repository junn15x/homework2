
import java.util.ArrayList;

public class ReportGenerator {
    public void generateStudentReport(String studentID, StudentManager sm, EnrollmentManager em){
       
        //find student by ID
        Student student = sm.findStudent(studentID);
        if(student == null){
            System.out.println("Student not found.");
            return;
        }
        //print info
        System.out.println("Student Report");
        System.out.println(student);
        System.out.println("-----------------");

        //get all enrollments for the student and print
        ArrayList<Enrollment> enrollments = em.getEnrollmentsByStudent(studentID);
        System.out.println("Enrollments:" + enrollments.size());
        for (int i = 0; i < enrollments.size(); i++) {
            System.out.println(enrollments.get(i));
            System.out.println("-----------------");
        }
        //calculate Gpa and print 
        double gpa = em.calculateStudentGpa(studentID);
        System.out.printf("Calculated GPA: %.2f%n", gpa);
    }

    public void generateCourseReport(String courseCode, CourseManager cm, EnrollmentManager em){
        //find course by ID
        Course course = cm.findCourse(courseCode);
        if(course == null){
            System.out.println("Course not found.");
            return;
        }
        //print info
        System.out.println("Course Report");
        System.out.println(course);
        System.out.println("-----------------");

        //get all enrollments for the course and print
        ArrayList<Enrollment> studentIds = em.getEnrollmentsByCourse(courseCode);
        System.out.println("Enrolled Students:" + studentIds.size());
        for (int i = 0; i < studentIds.size(); i++) {
            System.out.println(studentIds.get(i));
        }
        //calculate average grade and print
        double total = 0.0;
        int count = 0;
        for (int i = 0; i < studentIds.size(); i++) {
            if (studentIds.get(i).getGrade() != null) {
                total += studentIds.get(i).getGradePoints();
                count++;
            }
        }

        //print avg
        if (count == 0){
            System.out.println("No grades yet");
        } else {
            System.out.printf("Average grade: %.2f%n", total/ count);
        }
    }

    //print major and gpa
    public void generateMajorReport(String major, StudentManager sm){
        //get all students in the major
        ArrayList<Student> students = sm.getStudentsByMajor(major);
        if (students.isEmpty()){
            System.out.println("No Students in Major Found");
            return;
        }

        //print all student in major
        System.out.println("Major Report");
        System.out.println("----------------");
        for (int i =0; i <students.size(); i++){
            System.out.println(students.get(i));
            System.out.println("---------------");
        }

        //prints avg gpa and print
        double avgGpa = sm.getAverageGpaByMajor(major);
        System.out.printf("Average Gpa for %s: %.2f%n", major, avgGpa);
    }

    //print all honor students
    public void generateHonorRollReport(StudentManager sm, double minGpa){
        //get students above min gpa
        ArrayList<Student> honorStudents = sm.getHonorStudents(minGpa);
        if (honorStudents.isEmpty()) {
            System.out.println("No Honor Students");
            return;
        }

        //print all honor students
        System.out.println("Honor Roll Report: ");
        System.out.println("-------------------");
        for (int i =0; i < honorStudents.size(); i++){
            System.out.println(honorStudents.get(i).getFullName()+ " Gpa: " + honorStudents.get(i).getGpa());

        }


    }

}
