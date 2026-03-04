    import java.util.ArrayList;
    import java.util.Arrays;
    import java.util.Collections;
    import java.util.Comparator;
    import java.util.List;

    public class ArrayListOperationsDemo {
        public static void main(String[] args) {
        
            //create an array 
            Student[] studentArray = {
                new Student("S001", "Alvin", "Smith", "alvin@university.edu", 3.9, "Computer Science", 2),
                new Student("S002", "Bonnie", "Adams", "bonnie@university.edu", 3.2, "Mathematics", 3),
                new Student("S003", "Charlie", "Brown", "charlie@university.edu", 2.6, "Computer Science", 3)
            };

            //convert array to arraylist
            ArrayList<Student> studentList = new ArrayList<>(Arrays.asList(studentArray));

            //demostrate adding/removing after conversion
            studentList.add(new Student("S004", "Sam", "Jackson","sam@university.edu", 1.5, "Physics", 1));
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println(studentList.get(i).toString());
                System.out.println("Total Students: " + studentList.size());
                System.out.println("------------------------------------");
            }

            //demonstrate removing
            studentList.remove(1);
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println(studentList.get(i).toString());
                System.out.println("Students Left: " + studentList.size());
                System.out.println("------------------------------------");
            }

            //create a arraylist of students
            ArrayList<Student> studentArrayList = new ArrayList<>();
            studentArrayList.add(new Student("S005", "David", "Chen", "david@university.edu", 3.1, "Chemistry", 2));
            studentArrayList.add(new Student("S006", "Emily", "Ta", "emily@university.com", 3.7, "Biology", 3));

            //convert arraylist to array
            Student[] changeToArray = studentArrayList.toArray(new Student[0]);

            //print both verisonn
            System.out.println("ArrayList Version:");
            for (int i = 0; i < studentArrayList.size(); i++) {
                System.out.println(studentArrayList.get(i).toString());
                System.out.println("------------------------------------");
            }
            System.out.println("Array Version:");
            for (int i = 0; i < changeToArray.length; i++) {
                System.out.println(changeToArray[i].toString());
                System.out.println("------------------------------------");
            }

            //sublist operations
            ArrayList<Student> studentSubList = new ArrayList<>();
            studentSubList.add(new Student("S007", "Fiona", "Flora", "fiona@university.edu", 2.5, "Computer Science", 1));
            studentSubList.add(new Student("S008", "George", "Mason", "george@university.edu", 2.2, "Mathematics", 2));
            studentSubList.add(new Student("S009", "Jack", "Lee", "jack@university.com", 3.8, "Biology", 2));
            studentSubList.add(new Student("S010", "Tiffany", "Wa", "tiffany@university.com", 3.2, "Physics", 3));

            //use subList to get a portion
            List<Student> subList = studentSubList.subList(1, 4);
            System.out.println("Original Size: " + studentSubList.size());
            
            //remove a sublist
            subList.remove(1);
            System.out.println("Size after Removal: " + subList.size());
            System.out.println("Original Size: " + studentSubList.size());

            //arrayList sorting
            //sort by GPA in descending order
        Collections.sort(studentList, new Comparator<Student>() {
                @Override
                public int compare(Student s1, Student s2) {
                    return Double.compare(s2.getGpa(), s1.getGpa());
                }
            });

            //sort via alphabetically by last name
            Collections.sort(studentList, new Comparator<Student>() {
                @Override
                public int compare(Student s1, Student s2) {
                    return s1.getLastName().compareTo(s2.getLastName());
                }
            });

            //use indexof to find a student
            Student findStudent = new Student("S001", "Alvin", "Smith", "alvin@university.edu", 3.9, "Computer Science", 2);
            int index = studentList.indexOf(findStudent);
            if (index != -1) {
                System.out.println("Student Found: " + studentList.get(index));
            }else {
                System.out.println("Student Not Found");
            }

            //uses contains to check if student exists
            boolean studentExist = studentList.contains(findStudent);
            if (!studentExist) {
                System.out.println("Student Not Found");
            } else {
                System.out.println("Student Found: " + studentExist);
            }

            //sort 
            Collections.sort(studentList, new Comparator<Student>() {
                @Override
                public int compare(Student s1, Student s2) {
                    return s1.getStudentId().compareTo(s2.getStudentId());
                }
            });

            //search using binarySearch
            int binaryIndex = Collections.binarySearch(studentList, findStudent, new Comparator<Student>() {
                @Override
                public int compare(Student s1, Student s2) {
                    return s1.getStudentId().compareTo(s2.getStudentId());
                }
            });
            if (binaryIndex < 0) {
                System.out.println("Student Not Found: ");
            } else {
                System.out.println("Student Found: " + binaryIndex);
            }

        }
    }
