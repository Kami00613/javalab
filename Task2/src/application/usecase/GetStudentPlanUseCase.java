package application.usecase;

import domain.model.Course;
import domain.model.StudyPlan;

import domain.repository.StudentRepository;
import domain.repository.CourseRepository;
import domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class GetStudentPlanUseCase {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public GetStudentPlanUseCase(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudyPlanRepository studyPlanRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public List<Course> execute(String email) {
        if (studentRepository.findByEmail(email) == null) {
            throw new IllegalArgumentException(
                    "Студент не найден"
            );
        }

        List<Course> courses = new ArrayList<>();

        List<StudyPlan> plans =
                studyPlanRepository.findByStudentEmail(email);

        for (StudyPlan plan : plans) {
            Course course =
                    courseRepository.findById(plan.getCourseId());

            if (course != null) {
                courses.add(course);
            }
        }

        return courses;
    }
}