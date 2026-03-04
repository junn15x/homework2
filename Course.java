
import java.util.ArrayList;

public class Course {
    private String courseCode;
    private String courseName;
    private int credits;
    private String instructor;
    private int maxEnrollment;
    private ArrayList<String> prerequisites;

    //constructor
    public Course(String courseCode, String courseName, int credits, String instructor, int maxEnrollment, ArrayList<String> prerequisites) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.instructor = instructor;
        this.maxEnrollment = maxEnrollment;
        this.prerequisites = prerequisites;
    }

    //getters
    public String getCourseCode() {
        return courseCode;
    }
    public String getCourseName() {
        return courseName;
    }
    public int getCredits() {
        return credits;
    }
    public String getInstructor() {
        return instructor;
    }
    public int getMaxEnrollment() {
        return maxEnrollment;
    }

    //setters
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;  
    }
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    public void setCredits(int credits) {
        this.credits = credits;
    }
    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }
    public void setMaxEnrollment(int maxEnrollment) {
        this.maxEnrollment = maxEnrollment;
    }
    public void setPrerequisites(ArrayList<String> prerequisites) {
        this.prerequisites = prerequisites;
    }

    //toString
    @Override
    public String toString() {
        return "Course Code= " + courseCode + "\n" +
               "Course Name= " + courseName + "\n" +
               "Credits= " + credits + "\n" +
               "Instructor= " + instructor + "\n" +
               "Max Enrollment= " + maxEnrollment + "\n" +
               "Prerequisites= " + prerequisites;
    }

    //add prerequisite
    public void addPrerequisite(String courseCode) {
        prerequisites.add(courseCode);
    }

    // check if course code is prerequisite
    public boolean hasPrerequisite(String courseCode) {
        return prerequisites.contains(courseCode);
    }

    //return copy of prerequisites list
    public ArrayList<String> getPrerequisites() {
        return new ArrayList<>(prerequisites);
    }
}