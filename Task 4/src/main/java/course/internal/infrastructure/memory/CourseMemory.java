package course.internal.infrastructure.memory;

import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository("courseMemory")
public class CourseMemory implements CourseRepository {

    private final List<Course> courses = List.of(
            new Course(1, "Математика и программирование",
                    "Математические основы программирования"),

            new Course(2, "Программная инженерия",
                    "Разработка программного обеспечения"),

            new Course(3, "Компьютерные сети",
                    "Основы сетевых технологий"),

            new Course(4, "Информационная безопасность",
                    "Основы защиты информации"),

            new Course(5, "Java",
                    "Программирование на языке Java")
    );

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Optional<Course> findById(Integer id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return Optional.of(course);
            }
        }

        return Optional.empty();
    }
}