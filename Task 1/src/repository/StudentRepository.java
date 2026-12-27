package repository;

import entities.Student;

public interface StudentRepository {
    Student findByEmail(String email);
}
