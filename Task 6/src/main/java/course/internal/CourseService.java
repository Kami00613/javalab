package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.CreateCourseInfo;

import course.internal.domain.Course;
import course.internal.domain.Lesson;
import course.internal.domain.CourseRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional
    public CourseInfo createCourse(CreateCourseInfo info) {

        Course course = new Course(
                info.getTitle(),
                info.getDescription()
        );

        for (String title : info.getLessons()) {
            course.addLesson(title);
        }

        courseRepository.save(course);

        return toCourseInfo(course);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseInfo> getCourses() {

        List<CourseInfo> result = new ArrayList<>();

        for (Course course : courseRepository.findAll()) {
            result.add(toCourseInfo(course));
        }

        return result;
    }

    @Override
    @Transactional(readOnly = true)
    public CourseInfo getCourse(Integer id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Курс с id " + id + " не найден"
                ));

        return toCourseInfo(course);
    }

    private CourseInfo toCourseInfo(Course course) {

        List<String> lessons = new ArrayList<>();

        for (Lesson lesson : course.getLessons()) {
            lessons.add(lesson.getTitle());
        }

        return new CourseInfo(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                lessons
        );
    }
}