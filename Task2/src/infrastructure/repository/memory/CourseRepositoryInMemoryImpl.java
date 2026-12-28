package infrastructure.repository.memory;

import domain.model.Course;
import domain.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemoryImpl
        implements CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemoryImpl() {
        courses.add(new Course(
                1, "Математика и программирование",
                "Математические основы программирования"
        ));

        courses.add(new Course(
                2, "Программная инженерия",
                "Разработка программного обеспечения"
        ));

        courses.add(new Course(
                3, "Компьютерные сети",
                "Основы сетевых технологий"
        ));

        courses.add(new Course(
                4, "Информационная безопасность",
                "Основы защиты информации"
        ));

        courses.add(new Course(
                5, "Java",
                "Программирование на языке Java"
        ));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }

        return null;
    }
}