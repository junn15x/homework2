public class Enrollment {
    private String enrollmentId;
    private String studentId;
    private String courseCode;
    private String grade;
    private String semester;

    //constructor
    public Enrollment(String enrollmentId, String studentId, String courseCode, String grade, String semester) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.grade = grade;
        this.semester = semester;
    }

    //getters
    public String getEnrollmentId() {
        return enrollmentId;
    }
    public String getStudentId() {
        return studentId;
    }
    public String getCourseCode() {
        return courseCode; 
    }  
    public String getGrade() {
        return grade;
    }
    public String getSemester() {
        return semester;
    }

    //setters
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public void setSemester(String semester) {
        this.semester = semester;
    }

    //toString
    @Override
    public String toString() {
        return "Enrollment Id= " + enrollmentId + "\n" +
               "Student Id= " + studentId + "\n" +
               "Course Code= " + courseCode + "\n" +
               "Grade= " + grade + "\n" +
               "Semester= " + semester;
    }

    //convert letter grade to points
    public double getGradePoints() {
        if (grade == null) {
            return 0.0;
        }
        if (grade.equals("A")) {
            return 4.0;
        } else if (grade.equals("B")){
            return 3.0;
        } else if (grade.equals("C")) {
            return 2.0;
        } else if (grade.equals("D")) {
            return 1.0;
        } else if (grade.equals("F")) {
            return 0.0;
        } else {
            return 0.0;
        }
    }

    //return true if grade is A,B,C, or D
    public boolean isPassing() {
        if (grade == null) {
            return false;
        }
        return grade.equals("A") || grade.equals("B") || grade.equals("C") || grade.equals("D");
    }


}
