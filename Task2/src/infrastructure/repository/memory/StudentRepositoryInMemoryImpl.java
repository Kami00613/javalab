package infrastructure.repository.memory;

import domain.model.Student;
import domain.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemoryImpl
        implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemoryImpl() {
        students.add(new Student(
                "student@example.com", "Камила"
        ));
    }

    @Override
    public Student findByEmail(String email) {
        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                return student;
            }
        }

        return null;
    }
}
