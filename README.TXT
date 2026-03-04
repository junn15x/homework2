Student : this class is where we store student info like name/email/gpa/major.

Course: this is where we store all the course info like course code/instructor/credits

Enrollment: this class allows us to connect a student to a course. it holds their grade and semester.

Studentmanager: this is where we manage students, ex adding/remove/finding

courseManager : we manage course here, lets you add and find courses.

EnrollmentManager: this is where we manage enrollemnts like enroll students, assign, grades, calculate gpa.

ReportGenerator: this class is where we generate reports such as student report, course report, honor roll.

ArrayListUtils: this has reusable generic methods like findMax, filter, and swap.

GenericList: generic wrapper around arraylist that works with an type

genericStack: we are pushing values onto the stack and then "pop" by returning the value that was added last first

GenericQueue: stores a list of Strings using a queue. We are returning the value that was added first. 

Pair: we store 2 values of any time.

studentmanagementSystemmain : it is the main class that runs the program and creates everyhing we need aka the menu. 

ArrayListOperationsDemo: this class demonstrates the arraylist operations. ex sorting,searching and sublist

ArrayListvsArrayDemo: we compare arraylist and regular arrays base on their performance.


To compile do javac *.java and then java studentmanagementSystemmain to run 

Some design decision I made was making sure we checked if the student/course existed before we did anything
this way we can ensure there will not be any error. I also made the decision to seperate things just to keep it 
organized and ensure that the code looks clean. 

A challenge I had was part 6, I'm still having some issue with generics and I got a little confused with passing
parameters.

I've learn that arraylist is very useful compare to a array when working with arrays that will keep growing
It help get rid of having to worry about the size of the array.
For generic, I dont think I implemented everything I could but I've learned the difference in how to pass parameters better.

Based on my experience, ArrayList seems to be better since the size can increase while array has a fixed. Array also have its advantage where its
a lot faster if we are workin with fix array compared to a arraylist that keeps expanding. 