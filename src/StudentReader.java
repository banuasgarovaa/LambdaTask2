import java.io.*;
import java.util.ArrayList;

public class StudentReader {

    public static ArrayList<Student> loadStudents(String fileName) {
        ArrayList<Student> list = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                String name = parts[0];
                String surname = parts[1];
                int score = Integer.parseInt(parts[2]);

                Student s = new Student(name, surname, score);
                list.add(s);
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading file");
        }

        return list;
    }
}