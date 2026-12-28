package course.internal.domain;

import java.util.List;
import java.util.Optional;

public interface CourseRepository {

    void save(Course course);

    List<Course> findAll();

    Optional<Course> findById(Integer id);
}
