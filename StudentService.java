import java.util.*;

public class StudentService {

    private List<Student> students;

    public StudentService() {
        students = FileHandler.loadStudents();
    }

    public void addStudent(Student student) {
        students.add(student);
        FileHandler.saveStudents(students);
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == id) {
                it.remove();
                FileHandler.saveStudents(students);
                return true;
            }
        }
        return false;
    }
}
