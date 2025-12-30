import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> students = StudentReader.loadStudents("studentsEN.txt");
        System.out.println("Students with score 5:");

        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(s -> System.out.println(s));

        double avg = students.stream()
                .mapToInt(s -> s.getScore())
                .average()
                .orElse(0);
        System.out.println("Average score: " + avg);

        long count = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();

        System.out.println("Number of students with score 5: " + count);
    }
}