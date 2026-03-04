import java.util.ArrayList;

public class ArrayListVsArrayDemo {
    public static void main(String[] args) {
        ///array + arraylist
        Student[] studentArray = new Student[3];
        ArrayList<Student> studentArrayList = new ArrayList<>();

        //add them in
        studentArray[0] = new Student("S001", "Alvin", "Smith", "alvin@university.edu", 3.9, "Computer Science", 2);
        studentArray[1] = new Student("S002", "Bonnie", "Adams", "bonnie@university.edu", 3.2, "Mathematics", 3);
        studentArray[2] = new Student("S003", "Charlie", "Brown", "charlie@university.edu", 2.6, "Computer Science", 3);

        studentArrayList.add(new Student("S001", "Alvin", "Smith", "alvin@university.edu", 3.9, "Computer Science", 2));
        studentArrayList.add(new Student("S002", "Bonnie", "Adams", "bonnie@university.edu", 3.2, "Mathematics", 3));
        studentArrayList.add(new Student("S003", "Charlie", "Brown", "charlie@university.edu", 2.6, "Computer Science", 3));

        //array limitations
        System.out.println("Array Length: " + studentArray.length);

        //arraylist 
        System.out.println("ArrayList Current Size: " + studentArrayList.size());

        //array can't remove only change to null
        studentArray[1] = null;
        System.out.println("Array Can't Remove. Only can set to Null: " + studentArray.length);

        //arraylist can remove
        studentArrayList.remove(1);
        System.out.println("ArrayList Size After Remove: " + studentArrayList.size());

        //resize array , can only be done by making a new one
        Student[] resizeArray = new Student[5];
        for (int i = 0; i < studentArray.length; i++) {
            resizeArray[i] = studentArray[i];
        }
        System.out.println("Resized Array Length: " + resizeArray.length);

        //arraylist can resizewhenever
        studentArrayList.add(new Student("S005", "David", "Chen", "david@university.edu", 3.1, "Chemistry", 2));
        studentArrayList.add(new Student("S006", "Emily", "Ta", "emily@university.com", 3.7, "Biology", 3));
        System.out.println("ArrayList Resized : " + studentArrayList.size());

        //perforamance, time it takes to add 10k students
        long startTime = System.nanoTime();
        ArrayList<Student> performanceList = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            performanceList.add(new Student("S" + i, "First", "Last", "email@university.edu", 3.0, "Computer Science", 1));
        }
        long arrayListTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        Student[] performanceArray = new Student[10000];
        for (int i = 0; i < performanceArray.length; i++) {
            performanceArray[i] = new Student("S" + i, "First", "Last", "email@university.edu", 3.0, "Computer Science", 1);
        }
        long arrayTime = System.nanoTime() - startTime;

        //time to access 1,000 random students
        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            Student s = performanceList.get(i);
        }
        long arrayListAccessTime = System.nanoTime() - startTime;

        startTime = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            Student s = performanceArray[i];
        }
        long arrayAccessTime = System.nanoTime() - startTime;

        //comparison
        System.out.println("-------------------------------");
        System.out.println("Comparison Report" + "\n" +
                            "Array Fixed Size: " + resizeArray.length + "\n" +
                            "ArrayList Size: " + studentArrayList.size() + "\n" +
                            "ArrayList Time to add 10,000 students: " + (arrayListTime) + " ns" + "\n" +
                            "Array Time to add 10,000 students: " + (arrayTime) + " ns" + "\n" +
                            "ArrayList Time to access 1000 students: " + (arrayListAccessTime) + " ns" + "\n" +
                            "Array Time to access 1000 students: " + (arrayAccessTime) + " ns");


                            //You use an Array when you are working with a fixed amount of elements
                            //If we know the size and it wouldn't change. Using an array will almost always
                            //be better because we don't have to resize it.
                            //You use an ArrayList when the amount of elements will change or if you're 
                            //unsure if of the size beforehand.
                            //the only benefit of using an arrayList is that you can resize, remove or add an elements.

    }
}