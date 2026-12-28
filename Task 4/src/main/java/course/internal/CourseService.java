package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import course.internal.notifier.EnrollmentNotifier;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;
    private final Optional<EnrollmentNotifier> notifier;

    public CourseService(
            CourseRepository courseRepository,
            Optional<EnrollmentNotifier> notifier
    ) {
        this.courseRepository = courseRepository;
        this.notifier = notifier;
    }

    @Override
    public List<CourseInfo> getCourses() {
        List<CourseInfo> result = new ArrayList<>();

        for (Course course : courseRepository.findAll()) {
            result.add(toCourseInfo(course));
        }

        return result;
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Курс с id " + id + " не найден"
                ));

        return toCourseInfo(course);
    }

    @Override
    public CourseInfo enroll(Integer id) {
        CourseInfo course = getCourse(id);

        notifier.ifPresent(n -> n.notifyEnrollment(course));

        return course;
    }

    private CourseInfo toCourseInfo(Course course) {
        return new CourseInfo(
                course.getId(),
                course.getTitle(),
                course.getDescription()
        );
    }
}