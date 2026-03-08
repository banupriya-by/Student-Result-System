package srps;

import java.util.Arrays;
import java.util.Scanner;

import static srps.StudentDetails.validateMarks;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentDetails studentDetails = new StudentDetails();
        StudentService studentService = new StudentService();

        Student std = new Student();
        boolean value = true;
        while (value) {
            System.out.println("Choose one option : ");
            System.out.println("1. Add Student Details");
            System.out.println("2. Display student Details");
            System.out.println("3. Topper");
            System.out.println("4. Class Average");
            System.out.println("5. Students grouped by grade");
            System.out.println("6. Students got above 75");
            System.out.println("7. Exit");

            int opt = scanner.nextInt();

            if (opt == 7) {
                System.out.println("Exited successfully");
                value = false;
                break;
            }

            switch (opt) {
                case 1:
                    System.out.println("Enter number of students to add : ");
                    int n = scanner.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.println("Enter Student Roll NUmber : ");
                        int rollNumber = scanner.nextInt();

                        System.out.println("Enter Student Name : ");
                        String stdName = scanner.next();

                        System.out.println("Enter Kannada Marks : ");
                        int kannadaMarks = scanner.nextInt();
                        validateMarks(kannadaMarks);

                        System.out.println("Enter English Marks : ");
                        int englishMarks = scanner.nextInt();
                        validateMarks(englishMarks);

                        System.out.println("Enter Maths Marks : ");
                        int mathsMarks = scanner.nextInt();
                        validateMarks(mathsMarks);

                        System.out.println("Enter Java Marks : ");
                        int javaMarks = scanner.nextInt();
                        validateMarks(javaMarks);

                        System.out.println("Enter Python Marks : ");
                        int pythonMarks = scanner.nextInt();
                        validateMarks(pythonMarks);

                        studentDetails.addStudent(new Student(rollNumber, stdName, Arrays.asList(kannadaMarks, englishMarks, mathsMarks, javaMarks, pythonMarks)));
                    }
                    break;
                case 2:
                    System.out.println(studentDetails.studentList());
                    break;
                case 3:
                    studentService.findTopper(studentDetails.studentList());
                    break;
                case 4:
                    System.out.println(studentService.calculateClassAverage(studentDetails.studentList()));
                    break;
                case 5:
                    studentService.groupByGrade(studentDetails.studentList());
                    break;
                case 6:
                    System.out.println(studentService.filterAbove75(studentDetails.studentList()));
                    break;
                default:
                    System.out.println("Invalid Input, Try again!");
            }
        }

    }
}
