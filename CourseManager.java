import java.util.ArrayList;

public class CourseManager {
    private ArrayList<Course> courses;

    //constructor
    public CourseManager() {
        this.courses = new ArrayList<>();
    }

    // add course
    public void addCourse(Course course) {
        if (course == null || course.getCourseCode() == null || course.getCourseCode().isEmpty()) {
            return;
        }
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCourseCode().equals(course.getCourseCode())) {
                return;
            }
        }
        courses.add(course);
    }

    //finds course
    public Course findCourse(String courseCode) {
        if (courseCode == null || courseCode.isEmpty()) {
            return null;
        }
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCourseCode().equals(courseCode)) {
                return courses.get(i);
            }
        }
        return null;
    }

    //returns instructor' courses
    public ArrayList<Course> getCoursesByInstructor(String instructor) {
        ArrayList<Course> coursesByInstructor = new ArrayList<>();
        if (instructor == null || instructor.isEmpty()) {
            return coursesByInstructor;
        }
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getInstructor().equals(instructor)) {
                coursesByInstructor.add(courses.get(i));
            }
        }
        return coursesByInstructor;
    }

    // returns coruse student can take ( not already enrolled, prerequisites met
    public ArrayList<Course> getAvailableCourses(String studentId, StudentManager studentManager, EnrollmentManager enrollmentManager) {
        ArrayList<Course> availableCourses = new ArrayList<>();
        if (studentId == null || studentId.isEmpty() || studentManager == null || enrollmentManager == null) {
            return availableCourses;
        }
        Student student = studentManager.findStudent(studentId);
        if (student == null) {
            return availableCourses;
        }
        for (int i = 0; i < courses.size(); i++) {
            Course course = courses.get(i);
            boolean alreadyEnrolled = false;
            ArrayList<Enrollment> enrollments = enrollmentManager.getEnrollmentsByStudent(studentId);
            for (int j = 0; j < enrollments.size(); j++) {
                if (enrollments.get(j).getCourseCode().equals(course.getCourseCode())) {
                    alreadyEnrolled = true;
                    break;
                }
            }
            if (!alreadyEnrolled) {
                boolean prerequisitesMet = true;
                ArrayList<String> prerequisites = course.getPrerequisites();
                for (int k = 0; k < prerequisites.size(); k++) {
                    String prerequisiteCourseCode = prerequisites.get(k);
                    boolean prerequisiteMet = false;
                    for (int m = 0; m < enrollments.size(); m++) {
                        if (enrollments.get(m).getCourseCode().equals(prerequisiteCourseCode) && enrollments.get(m).getGradePoints() >= 2.0) {
                            prerequisiteMet = true;
                            break;
                        }
                    }
                    if (!prerequisiteMet) {
                        prerequisitesMet = false;
                        break;
                    }
                }
                if (prerequisitesMet) {
                    availableCourses.add(course);
                }
            }
        }
        return availableCourses;
    }

    //prints all course
    public void printAllCourses() {
        for (int i = 0; i < courses.size(); i++) {
            System.out.println(courses.get(i).toString());
            System.out.println();
        }
    }

    // return number of course
    public int getCourseCount() {
        return courses.size();
    }
}
