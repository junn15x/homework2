import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    //constructor
    public StudentManager() {
        students = new ArrayList<>();
    }
    //addstudent
    public void addStudent(Student student) {
        if (student == null || student.getStudentId() == null || student.getStudentId().isEmpty()){
            return;
        }
        for (int i =0 ; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(student.getStudentId())) {
                return;
            }
        }
        students.add(student);
    }

    //removestudents
    public boolean removeStudent(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            return false;
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    //findstudent
    public Student findStudent(String studentId) {
        if (studentId == null || studentId.isEmpty()) {
            return null;
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId().equals(studentId)) {
                return students.get(i);
            }
        }
        return null;
    }

    // returns students in major
    public ArrayList<Student> getStudentsByMajor(String major) {
        ArrayList<Student> studentsInMajor = new ArrayList<>();
        if (major == null || major.isEmpty()) {
            return studentsInMajor;
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getMajor().equals(major)) {
                studentsInMajor.add(students.get(i));
            }
        }
        return studentsInMajor;
    }

    // returns student in year
    public ArrayList<Student> getStudentsByYear(int year) {
        ArrayList<Student> studentsInYear = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getYear() == year) {
                studentsInYear.add(students.get(i));
            }
        }
        return studentsInYear;
    }
    
    //returns students with gpa >= minGpa
    public ArrayList<Student> getHonorStudents(double minGpa) {
        ArrayList<Student> honorStudents = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getGpa() >= minGpa) {
                honorStudents.add(students.get(i));
            }
        }
        return honorStudents;
    }

    // calculate average gpa
    public double getAverageGpa() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double totalGpa = 0.0;
        for (int i = 0; i < students.size(); i++) {
            totalGpa += students.get(i).getGpa();
        }
        return totalGpa / students.size();
    }

    //calculate avg gpa for major
    public double getAverageGpaByMajor(String major) {
        double totalGpa = 0.0;
        int count = 0;

        if (major == null || major.isEmpty()) {
            return 0.0;
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getMajor().equals(major)) {
                totalGpa += students.get(i).getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return totalGpa / count;
    }

    //prints all students info
    public void printAllStudents() {
        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i).toString());
            System.out.println("------------------------------------");
        }
    }

    //returns number of students
    public int getTotalStudents() {
        return students.size();
    }  

    //return list of all unique majors
    public ArrayList<String> getAllMajors() {
        ArrayList<String> majors = new ArrayList<>();
        for (int i = 0; i < students.size(); i++) {
            String major = students.get(i).getMajor();
            if (!majors.contains(major)) {
                majors.add(major);
            }
        }
        return majors;
    }

}
