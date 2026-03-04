public class Student implements Comparable<Student> {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private double gpa;
    private String major;
    private int year;

    //constructor

    public Student(String studentId, String firstName, String lastName, String email, double gpa, String major, int year) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.gpa = gpa;
        this.major = major;
        this.year = year;
    }   

    //getters
    public String getStudentId() {
        return studentId;
    }   
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {  
        return lastName;
    }
    public String getEmail() {
        return email;
    }
    public double getGpa() {
        return gpa;
    }
    public String getMajor() {
        return major;
    }
    public int getYear() {
        return year;
    }

    //setters
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;  
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    public void setMajor(String major) {
        this.major = major;
    }
    public void setYear(int year) {
        this.year = year;
    }

    //toString method
    @Override
    public String toString() {
        return  "Student Id= " + studentId + "\n" +
                "First Name= " + firstName + "\n" +
                "Last Name= " + lastName + "\n" + 
                "Email= " + email + "\n" +
                "Gpa= " + gpa + "\n" +
                "Major= " + major + "\n" +
                "Year= " + year;
    }

    //equals 
    @Override
    public boolean equals(Object obj) {
        if (this == obj)      //avoids comparing to itself by checking if they are the same
            return true;
        if (obj == null || getClass() != obj.getClass()) //check if its null or different class
            return false;
        Student other = (Student) obj; //cast obj to student
        return studentId.equals(other.studentId); //compares
        }

    //hashCode
    @Override
    public int hashCode() {
        return studentId.hashCode(); //uses studentid
    }
    //full name
    public String getFullName() {
        return firstName + " " + lastName; 
    }
    //compareTo
    @Override
    public int compareTo(Student other) {
        if(other == null){
            System.out.println("ERROR");
            return 0;
        }
        return Double.compare(gpa, other.gpa);
    }
}
