package repository;

import entities.Course;
import java.util.List;

public interface CourseRepository {
    List<Course> findAll();

    Course findById(int id);
}
