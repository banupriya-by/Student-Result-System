package srps;

import java.util.ArrayList;
import java.util.List;

public class StudentDetails{

    ArrayList<Student> students = new ArrayList<Student>();


    public void addStudent(Student student){
        students.add(student);
    }

    public List<Student> studentList(){

        return students;
    }

    public static void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Invalid marks");
        }
    }

}
