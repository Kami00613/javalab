package service;

import entities.Course;
import entities.Student;
import entities.StudyPlan;

import repository.CourseRepository;
import repository.StudentRepository;
import repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudyPlanRepository studyPlanRepository;

    public StudyPlanService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudyPlanRepository studyPlanRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public void addCourse(String email, int courseId) {
        Student student = studentRepository.findByEmail(email);

        if (student == null) {
            throw new IllegalArgumentException(
                    "Студент не найден"
            );
        }

        Course course = courseRepository.findById(courseId);

        if (course == null) {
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

        StudyPlan studyPlan = new StudyPlan(email, courseId);

        studyPlanRepository.save(studyPlan);
    }

    public List<Course> getStudentPlan(String email) {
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

            courses.add(course);
        }

        return courses;
    }
}