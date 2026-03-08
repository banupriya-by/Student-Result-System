package srps;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.groupingBy;

public class StudentService {

    public void findTopper(List<Student> students) {
        Student topper = students.stream().max(Comparator.comparing(Student::calculateAverage)).orElse(null);
        System.out.println("Class Topper ; " + topper);
    }

    public double calculateClassAverage(List<Student> students) {
        double average = students.stream().mapToDouble(student -> student.calculateAverage()).average().orElse(0);
        return average;
    }

    public void groupByGrade(List<Student> students) {
        Map<String, List<Student>> groupedStudents = students.stream().collect(groupingBy(student -> student.calculateGrade()));
        groupedStudents.forEach((grade, studentList) -> {
            System.out.println("Grade: " + grade);
            studentList.forEach(student -> System.out.println(student));
        });
    }

    public List<Student> filterAbove75(List<Student> students) {
        List<Student>  filteredStudents = students.stream().filter(student -> student.calculateAverage()>75).toList();
        return filteredStudents;
    }
}
