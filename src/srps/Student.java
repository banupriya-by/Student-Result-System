package srps;

import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

public class Student {

    private int rollNumber;
    private String stdName;
    private List<Integer> marks;
//    private int kannadaMarks;
//    private int englishMarks;
//    private int mathsMarks;
//    private int javaMarks;
//    private int pythonMarks;

    public Student() {

    }

    public Student(int rollNumber, String stdName, List<Integer> marks) {
        this.rollNumber = rollNumber;
        this.stdName = stdName;
        this.marks = new ArrayList<>(marks);
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getStdName() {
        return stdName;
    }

    public void setStdName(String stdName) {
        this.stdName = stdName;
    }

    public List<Integer> getMarks() {
        return marks;
    }

    public void setMarks(List<Integer> marks) {
        this.marks = marks;
    }


    public double calculateAverage() {
        double sum = 0;
        double avg=0;
        try {
            if (!marks.isEmpty()) {
                for (Integer mark : marks) {
                    sum += mark;
                }
            }
        } catch (EmptyStackException e) {
            System.out.println("Marks not entered");
        }
        avg = sum / 5;
        return avg;
    }

    public String calculateGrade() {
        double average = calculateAverage();
        String grade = (average <= 100 && average > 90) ? "A"
                : (average > 80 && average <= 90) ? "B"
                : (average > 70 && average <= 80) ? "C"
                : (average >= 50 && average <= 70) ? "D"
                : "Fail";
        return grade;
    }

    @Override
    public String toString() {
        return "\nStudent{" +
                "rollNumber=" + rollNumber +
                ", stdName='" + stdName + '\'' +
                ", marks=" + marks +
                ", Average=" + calculateAverage() +
                ", Grade=" + calculateGrade() +
                '}';
    }
}
