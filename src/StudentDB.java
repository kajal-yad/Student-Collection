import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class StudentDB {

    private Map<Integer, Student> studentMap = new HashMap<>();

    // Add student
    public void addStudent(Student s) {
        studentMap.put(s.getRollno(), s);
    }

    // View all students
    public void viewStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for (Student s : studentMap.values()) {
            System.out.println(s);
        }
    }

    // Search student by roll number
    public Student searchStudent(int rollNo) {
        return studentMap.get(rollNo);
    }

    // Delete student by roll number
    public boolean deleteStudent(int rollNo) {
        return studentMap.remove(rollNo) != null;
    }

    // Sort by name
    public void sortByName() {
        List<Student> list = new ArrayList<>(studentMap.values());
        list.sort(Comparator.comparing(Student::getName));
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // Sort by roll number
    public void sortByRollNo() {
        List<Student> list = new ArrayList<>(studentMap.values());
        list.sort(Comparator.comparingInt(Student::getRollno));
        for (Student s : list) {
            System.out.println(s);
        }
    }
}
