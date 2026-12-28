package course.internal;

import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MemoryCourseService {

    private final CourseRepository courseRepository;

    public MemoryCourseService(
            @Qualifier("courseMemory")
            CourseRepository courseRepository
    ) {
        this.courseRepository = courseRepository;
    }

    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Курс с id " + id + " не найден"
                ));

        return new CourseInfo(
                course.getId(),
                course.getTitle(),
                course.getDescription()
        );
    }
}