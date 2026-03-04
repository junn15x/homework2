
import java.util.ArrayList;

public class EnrollmentManager {
    private ArrayList<Enrollment> enrollments;

    //constructor
    public EnrollmentManager() {
        enrollments = new ArrayList<>();
    }

    //create enrollment
    public void enrollStudent(String studentId, String courseCode, String semester) {
        if (studentId == null || studentId.isEmpty() || courseCode == null || courseCode.isEmpty() || semester == null || semester.isEmpty()) {
            return;
        }
        String enrollmentId = "E" +String.format("%03d", enrollments.size() +1);
        for (int i = 0; i < enrollments.size(); i++) { //duplicate check
            if (enrollments.get(i).getEnrollmentId().equals(enrollmentId)) {
                return;
            }
        }
        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseCode, null, semester);
        enrollments.add(enrollment);
    }

    //remove enrollment
    public boolean dropEnrollment(String enrollmentId) {
        if (enrollmentId == null || enrollmentId.isEmpty()) {
            return false;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getEnrollmentId().equals(enrollmentId)) {
                enrollments.remove(i);
                return true;
            }
        }
        return false;
    }

    //finds enrollment
    public Enrollment findEnrollment(String enrollmentId) {
        if (enrollmentId == null || enrollmentId.isEmpty()) {
            return null;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getEnrollmentId().equals(enrollmentId)) {
                return enrollments.get(i);
            }
        }
        return null;
    }

    // returns student's enrollments
    public ArrayList<Enrollment> getEnrollmentsByStudent(String studentId) {
        ArrayList<Enrollment> studentEnrollments = new ArrayList<>();
        if (studentId == null || studentId.isEmpty()) {
            return studentEnrollments;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getStudentId().equals(studentId)) {
                studentEnrollments.add(enrollments.get(i));
            }
        }
        return studentEnrollments;
    }

    //return course enrollments
    public ArrayList<Enrollment> getEnrollmentsByCourse(String courseCode) {
        ArrayList<Enrollment> courseEnrollments = new ArrayList<>();
        if (courseCode == null || courseCode.isEmpty()) {
            return courseEnrollments;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getCourseCode().equals(courseCode)) {
                courseEnrollments.add(enrollments.get(i));
            }
        }
        return courseEnrollments;
    }

    //assigns grade to enrollment
    public boolean assignGrade(String enrollmentId, String grade) {
        if (enrollmentId == null || enrollmentId.isEmpty() || grade == null || grade.isEmpty()) {
            return false;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getEnrollmentId().equals(enrollmentId)) {
                enrollments.get(i).setGrade(grade);
                return true;
            }
        }
        return false;
    }

    //calculates GPA from enrollments
    public double calculateStudentGpa(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            return 0.0;
        }
        double totalPoints = 0.0;
        int count = 0;
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getStudentId().equals(studentId) && enrollments.get(i).getGrade() != null){
                totalPoints += enrollments.get(i).getGradePoints();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return totalPoints / count;
    }

    //returns list of student ID
    public ArrayList<String> getStudentsInCourse(String courseCode) {
        ArrayList<String> studentIds = new ArrayList<>();
        if (courseCode == null || courseCode.isEmpty()) {
            return studentIds;
        }
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getCourseCode().equals(courseCode)) {
                studentIds.add(enrollments.get(i).getStudentId());
            }
         }
         return studentIds;
    }

    //returns number of students in course
    public int getEnrollmentCount(String courseCode) {
        if (courseCode == null || courseCode.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getCourseCode().equals(courseCode)) {
                count++;
            }
        }
        return count;
    }

    //prints all enrollments
    public void printAllEnrollments() {
        for (int i = 0; i < enrollments.size(); i++) {
            System.out.println(enrollments.get(i).toString());
            System.out.println("------------------------------------");
        }
    }
}
