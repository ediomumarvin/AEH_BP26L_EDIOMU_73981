package pl.pp;
import java.util.*;

public class Task11 {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("12345", "Marvin", "James", Arrays.asList(4, 5, 3, 5)),
                new Student("67890", "Anna", "Kiza", Arrays.asList(5, 5, 4, 4)),
                new Student("54321", "Paul", "Walker", Arrays.asList(2, 3, 2, 4)),
                new Student("09876", "Cathy", "Trina", Arrays.asList(5, 4, 4, 5))
        );

        Student bestStudent = students.get(0);
        double highestAvg = bestStudent.getAverage();

        double total = 0;

        for (Student s : students) {
            double avg = s.getAverage();
            total += avg;

            if (avg > highestAvg) {
                highestAvg = avg;
                bestStudent = s;
            }
        }

        double classAverage = total / students.size();

        System.out.println("Student with the highest average: "
                + bestStudent.getFirstName() + " "
                + bestStudent.getLastName()
                + " (" + bestStudent.getIndexNumber() + ") - Average: "
                + highestAvg);

        students.sort(Comparator.comparing(Student::getLastName));

        System.out.println("\nStudents sorted by last names:");

        for (Student s : students) {
            System.out.println(
                    s.getFirstName() + " " +
                            s.getLastName() + " (" +
                            s.getIndexNumber() + ") - Average: " +
                            s.getAverage()
            );
        }

        System.out.println("\nClass average: " + classAverage);
    }
}