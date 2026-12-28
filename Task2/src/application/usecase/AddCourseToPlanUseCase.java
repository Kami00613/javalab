package application.usecase;

import domain.model.StudyPlan;

import domain.repository.StudentRepository;
import domain.repository.CourseRepository;
import domain.repository.StudyPlanRepository;

import java.util.List;

public class AddCourseToPlanUseCase {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public AddCourseToPlanUseCase(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudyPlanRepository studyPlanRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public void execute(String email, int courseId) {
        if (studentRepository.findByEmail(email) == null) {
            throw new IllegalArgumentException(
                    "Студент не найден"
            );
        }

        if (courseRepository.findById(courseId) == null) {
            throw new IllegalArgumentException(
                    "Курс с id " + courseId + " не найден"
            );
        }

        List<StudyPlan> plans =
                studyPlanRepository.findByStudentEmail(email);

        for (StudyPlan plan : plans) {
            if (plan.getCourseId() == courseId) {
                throw new IllegalArgumentException(
                        "Этот курс уже есть в плане обучения"
                );
            }
        }

        studyPlanRepository.save(
                new StudyPlan(email, courseId)
        );
    }
}